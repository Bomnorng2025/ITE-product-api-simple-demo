package co.istad.productapisimpledemo.dto.auth;

public record UserUpdateRequest(
        String firstName,
        String lastName,
        String gender,
        String biography,
        String profileUrl
) {
}
