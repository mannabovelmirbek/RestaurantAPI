package peaksoft.restaurantapi.dto.menuitem;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record MenuItemRequest(
        @NotBlank(message = "Name cannot be blank")
        String name,

        @NotBlank(message = "Image cannot be blank")
        String image,

        @NotNull(message = "Price cannot be null")
        @DecimalMin(value = "0.0", inclusive = false, message = "Price must be greater than 0")
        BigDecimal price,

        @NotBlank(message = "Description cannot be blank")
        String description,

        @NotNull(message = "isVegetarian cannot be null")
        Boolean isVegetarian,

        @NotNull(message = "Subcategory ID cannot be null")
        Long subcategoryId,

        @NotNull(message = "Restaurant ID cannot be null")
        Long restaurantId
) {}
