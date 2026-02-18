package peaksoft.restaurantapi.dto.subcategory;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record SubcategoryRequest(
        @NotBlank(message = "Name cannot be blank")
        String name,

        @NotNull(message = "Category ID cannot be null")
        Long categoryId
) {}
