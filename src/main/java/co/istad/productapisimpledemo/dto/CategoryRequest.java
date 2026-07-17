package co.istad.productapisimpledemo.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CategoryRequest(
        @Size(min = 1, max = 100)
        @NotNull(message = "Name is required..!")
        String name,

        @Size(min = 1, max = 100)
        String description,
        String icon,
        Integer parentCategoryId
) {
}
