package peaksoft.restaurantapi.dto.stoplist;

import java.time.LocalDate;

public record StopListResponse(
        Long id,
        String reason,
        LocalDate date,
        Long menuItemId,
        String menuItemName
) {}
