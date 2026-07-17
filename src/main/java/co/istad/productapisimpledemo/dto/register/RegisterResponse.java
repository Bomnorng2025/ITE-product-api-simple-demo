package co.istad.productapisimpledemo.dto.register;

import lombok.Builder;

@Builder
public record RegisterResponse(
        String id,
        String username,
        String firstName,
        String lastName,
        String email,
        String gender,
        String biography
) {
}
