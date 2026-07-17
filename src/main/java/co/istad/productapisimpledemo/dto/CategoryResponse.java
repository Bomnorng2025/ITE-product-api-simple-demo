package co.istad.productapisimpledemo.dto;

import java.util.List;

public record CategoryResponse(
        Integer id,
        String name,
        String description,
        Boolean isDeleted,

        List<CategoryResponse> subCategories
) {
}
