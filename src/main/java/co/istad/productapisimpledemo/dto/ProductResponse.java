package co.istad.productapisimpledemo.dto;

import co.istad.productapisimpledemo.entity.Category;

public record ProductResponse (
        Integer id,
        String name,
        String description,
        Float price,
        CategoryResponse category
) {
}
