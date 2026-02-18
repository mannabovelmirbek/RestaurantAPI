package peaksoft.restaurantapi.dto.category;

import peaksoft.restaurantapi.dto.subcategory.SubcategoryResponse;

import java.util.List;

public record CategoryWithSubsResponse(
        Long id,
        String name,
        List<SubcategoryResponse> subcategories) {
}
