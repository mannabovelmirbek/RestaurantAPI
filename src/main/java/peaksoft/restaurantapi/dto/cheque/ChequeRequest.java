package peaksoft.restaurantapi.dto.cheque;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public record ChequeRequest(
        @NotNull(message = "Waiter ID cannot be null")
        Long waiterId,

        @NotNull(message = "Restaurant ID cannot be null")
        Long restaurantId,

        @NotNull(message = "Menu items cannot be null")
        @Size(min = 1, message = "At least one menu item required")
        List<Long>menuItemIds
) {
}
