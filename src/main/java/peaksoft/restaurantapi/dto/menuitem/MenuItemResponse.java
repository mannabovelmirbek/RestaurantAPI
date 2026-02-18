package peaksoft.restaurantapi.dto.menuitem;

import java.math.BigDecimal;

public record MenuItemResponse(
        Long id,
        String name,
        String image,
        BigDecimal price,
        String description,
        Boolean isVegetarian,
        Long subcategoryId,
        String subcategoryName,
        Long categoryId,
        String categoryName,
        Long restaurantId,
        String restaurantName
) {}
