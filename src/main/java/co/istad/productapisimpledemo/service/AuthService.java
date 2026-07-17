package co.istad.productapisimpledemo.service;

import co.istad.productapisimpledemo.dto.auth.UserUpdateRequest;
import co.istad.productapisimpledemo.dto.register.RegisterRequest;
import co.istad.productapisimpledemo.dto.register.RegisterResponse;
import co.istad.productapisimpledemo.dto.user.UserResponse;
import jakarta.validation.Valid;

public interface AuthService {
    RegisterResponse register(RegisterRequest request);
    UserResponse updateUser(String keycloakId, @Valid UserUpdateRequest request);
    void forgotPassword(String email);
}
