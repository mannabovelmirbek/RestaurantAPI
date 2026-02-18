package peaksoft.restaurantapi.dto.subcategory;

public record SubcategoryResponse(
        Long id,
        String name,
        Long categoryId,
        String categoryName
) {}
