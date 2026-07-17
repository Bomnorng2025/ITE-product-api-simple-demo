package co.istad.productapisimpledemo.dto;

import co.istad.productapisimpledemo.entity.Category;

import java.math.BigDecimal;
import java.util.Set;

public record ProductResponse (
        Integer id,
        String name,
        String description,
        BigDecimal price,
        String slug,
        String thumbnail,
        Integer qty,
        CategoryResponse category,

        Set<String> tags
) {
}
