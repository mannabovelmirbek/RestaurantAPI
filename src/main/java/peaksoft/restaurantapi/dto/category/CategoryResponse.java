package peaksoft.restaurantapi.dto.category;

import lombok.Builder;

public record CategoryResponse(
        Long id,
        String name
) {
}
