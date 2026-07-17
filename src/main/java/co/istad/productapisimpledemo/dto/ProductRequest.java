package co.istad.productapisimpledemo.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.util.Set;

public record ProductRequest (
        @NotBlank(message = "name is required")
        String name,
        @NotBlank(message = "description is required")
        String description,
        @NotNull(message = "price is required")
        @Positive(message = "price must be positive")
        @DecimalMin(value = "0.0", inclusive = false, message = "price must be greater than 0 ...")
        BigDecimal price,
        Boolean isAvailable,
        String thumbnail,

        @Positive
        @NotNull(message = "qty is required...!")
        Integer qty,

        @NotNull(message = "category is required..!")
        Integer categoryId,
        Set<Long> tagId
) {
}
