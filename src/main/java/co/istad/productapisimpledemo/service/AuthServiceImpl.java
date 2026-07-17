package co.istad.productapisimpledemo.service;

import co.istad.productapisimpledemo.dto.auth.UserUpdateRequest;
import co.istad.productapisimpledemo.dto.register.RegisterRequest;
import co.istad.productapisimpledemo.dto.register.RegisterResponse;
import co.istad.productapisimpledemo.dto.user.UserResponse;
import co.istad.productapisimpledemo.entity.Profile;
import co.istad.productapisimpledemo.entity.User;
import co.istad.productapisimpledemo.mapper.UserMapper;
import co.istad.productapisimpledemo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.keycloak.admin.client.CreatedResponseUtil;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.resource.UserResource;
import org.keycloak.representations.idm.ClientRepresentation;
import org.keycloak.representations.idm.CredentialRepresentation;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthServiceImpl implements AuthService {

    private final Keycloak keycloak;
    private final UserMapper userMapper;
    private final UserRepository userRepository;
    @Value("${keycloak.realm}")
    private String realm;
    @Value("${keycloak.client-id}")
    private String clientId;

    private ClientRepresentation getClientById(String clientId) {
        return keycloak.realm(realm)
                .clients()
                .findByClientId(clientId)
                .stream()
                .findFirst()
                .orElseThrow(
                        () -> new NoSuchElementException("-> No client with id = " + clientId)
                );
    }

    private RegisterResponse createUserInKeycloak(RegisterRequest request) {
        var userRepresentation = new UserRepresentation();
        userRepresentation.setUsername(request.username());
        userRepresentation.setEmail(request.email());
        userRepresentation.setFirstName(request.firstName());
        userRepresentation.setLastName(request.lastName());

//        email verified , enable account
        userRepresentation.setEnabled(true);
        userRepresentation.setEmailVerified(true);

        Map<String, List<String>> attributes = new HashMap<>();
        attributes.put("email", List.of(request.email()));
        attributes.put("biography", List.of(request.biography()));

        userRepresentation.setAttributes(attributes);

//        credential -> password
        var cred = new CredentialRepresentation();
        cred.setTemporary(false);
        cred.setType(CredentialRepresentation.PASSWORD);
        cred.setValue(request.password());

        userRepresentation.setCredentials(List.of(cred));

        var resourceResource = keycloak.realm(realm).users();
        try(var response = resourceResource.create(userRepresentation)) {
            if (response.getStatus() == 201) {
                String userId = CreatedResponseUtil.getCreatedId(response);
                UserResource userResource = keycloak.realm(realm).users().get(userId);

                var client = getClientById(clientId);

                var roleRepresentation = keycloak.realm(realm)
                        .clients().get(client.getId())
                        .roles().get("CUSTOMER").toRepresentation();

                userResource.roles().clientLevel(client.getId())
                        .add(List.of(roleRepresentation));

                return userMapper.toRegisterResponse(userRepresentation);
            } else {
                throw new RuntimeException("Error creating user in keycloak..!");
            }
        } catch (Exception exception) {
            exception.printStackTrace();
            log.error("-> Error creating user in keycloak", exception);
            throw new RuntimeException("Error creating user in keycloak..!");
        }
//        return null;
    }

    @Override
    public RegisterResponse register(RegisterRequest request) {

        if (!request.password().equals(request.confirmedPassword())) {
            throw new RuntimeException("Password don't match..!");
        }

        var kcResponse = createUserInKeycloak(request);
        User user = new User();

        log.info("-> value of kc ID : {}", kcResponse.id());
        user.setId(kcResponse.id());
        user.setEmail(kcResponse.email());
        user.setUsername(kcResponse.username());

        Profile profile = new Profile();
        profile.setFirstName(kcResponse.firstName());
        profile.setLastName(kcResponse.lastName());
        profile.setGender(request.gender());
        profile.setBio(request.biography());
        profile.setUser(user);

        user.setProfile(profile);
        var createdUser = userRepository.save(user);
        return userMapper.toRegisterResponse(createdUser);
    }

//    ------------------------------

    @Override
    public UserResponse updateUser(String keycloakId, UserUpdateRequest request) {
        // 1 update the spring side first
        var oldUser = userRepository.findByKeycloakUserId(keycloakId)
                .orElseThrow(()-> new NoSuchElementException("User with id "+ keycloakId + "not found"));
        var oldProfile = oldUser.getProfile();
        if (request.firstName()!=null)
            oldProfile.setFirstName(request.firstName());
        if (request.lastName()!= null)
            oldProfile.setLastName(request.lastName());
        if (request.gender()!= null)
            oldProfile.setGender(request.gender());
        if (request.biography()!= null)
            oldProfile.setBio(request.biography());
        oldUser.setProfile(oldProfile);

        var updateUser = userRepository.save(oldUser);

        try {
            var userResource = keycloak
                    .realm(realm)
                    .users().get(keycloakId);
            var userRep = userResource.toRepresentation();
            if (request.firstName()!=null)
                userRep.setFirstName(request.firstName());
            if (request.lastName()!=null)
                userRep.setLastName(request.lastName());

            Map<String,List<String>> attributes = (userRep.getAttributes()!=null
                    ? new HashMap<>(userRep.getAttributes()):new HashMap<>()
            );

            if (request.gender()!=null)
                attributes.put("gender",List.of(request.gender()));
            if (request.biography()!= null)
                attributes.put("biography",List.of(request.biography()));
            userRep.setAttributes(attributes);
            userResource.update(userRep);
            return userMapper.toResponse(updateUser);
        }catch (Exception ex){
            ex.printStackTrace();
            log.error("Error saving user in keycloak ", ex);
            throw new RuntimeException("Error saving user in keycloak");
        }
    }

    @Override
    public void forgotPassword(String email) {
        try{

            var listUserRepresentation = keycloak
                    .realm(realm)
                    .users()
                    .searchByEmail(email,true);
            if (listUserRepresentation.isEmpty()){
                log.warn("sending reset password to no existent user with email {}",email);
                return;
            }

            var kcUserId = listUserRepresentation.getFirst().getId();
            var userResource = keycloak.realm(realm).users().get(kcUserId);
            log.info("Sending reset password to user with id {}",kcUserId);
            userResource.executeActionsEmail(List.of("UPDATE_PASSWORD"));

        }catch (Exception ex){
            ex.printStackTrace();
            log.error("Error saving user in keycloak",ex);
            throw new RuntimeException("Error saving user in keycloak");
        }
    }
}
