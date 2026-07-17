package co.istad.productapisimpledemo.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record TagRequest(
        @Size(max = 50)
        @NotNull
        String name
) {
}
