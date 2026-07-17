package co.istad.productapisimpledemo.dto.register;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Builder;

@Builder
public record RegisterRequest(
        @NotBlank(message = "username is required..!")
        @Size(min = 3, max = 255)
        String username,
        @NotBlank(message = "password is required..!")
        @Size(min = 8, max = 255)
        String password,
        @NotBlank(message = "confirmed password is required..!")
        @Size(min = 8, max = 255)
        String confirmedPassword,
        @NotBlank(message = "email is required..!")
        @Email
        @Size(max = 255)
        String email,
        String firstName,
        String lastName,
        @NotBlank(message = "gender is required..!")
        String gender,
        String biography
) {
}
