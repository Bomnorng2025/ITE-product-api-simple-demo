package co.istad.productapisimpledemo.service;

import co.istad.productapisimpledemo.dto.user.CreateUserRequest;
import co.istad.productapisimpledemo.dto.user.UserResponse;
import co.istad.productapisimpledemo.entity.Profile;
import co.istad.productapisimpledemo.mapper.UserMapper;
import co.istad.productapisimpledemo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserMapper userMapper;
    private final UserRepository userRepository;

    @Override
    public List<UserResponse> getAllUsers() {
        return userRepository.findAll().stream().
                map(userMapper::toResponse).toList();
    }

    @Override
    public UserResponse createUser(CreateUserRequest userRequest) {

        var user = userMapper.toEntity(userRequest);
        var profile = new Profile();

        profile.setBio(userRequest.bio());
        profile.setProfileUrl(userRequest.profileUrl());

        profile.setUser(user);

        user.setProfile(profile);
        return userMapper.toResponse(userRepository.save(user));
    }

    @Override
    public UserResponse getUserByKeycloakId(String keycloakId) {
        return userMapper.toResponse(
                userRepository.findByKeycloakUserId(keycloakId)
                        .orElseThrow(
                                () -> new NoSuchElementException("user not found with id = " + keycloakId)
                        )
        );
    }
}
