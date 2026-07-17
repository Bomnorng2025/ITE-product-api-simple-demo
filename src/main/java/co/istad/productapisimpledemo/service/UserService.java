package co.istad.productapisimpledemo.service;

import co.istad.productapisimpledemo.dto.user.CreateUserRequest;
import co.istad.productapisimpledemo.dto.user.UserResponse;

import java.util.List;

public interface UserService {
    List<UserResponse> getAllUsers();
    UserResponse createUser(CreateUserRequest userRequest);

    UserResponse getUserByKeycloakId(String keycloakId);
}
