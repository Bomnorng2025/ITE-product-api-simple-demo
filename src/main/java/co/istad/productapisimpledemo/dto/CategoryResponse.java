package co.istad.productapisimpledemo.dto;

public record CategoryResponse(
        Integer id,
        String name,
        String description,
        Boolean isDeleted
) {
}
