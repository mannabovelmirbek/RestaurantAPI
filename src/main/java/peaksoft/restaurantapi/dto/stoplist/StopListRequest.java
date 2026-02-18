package peaksoft.restaurantapi.dto.stoplist;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record StopListRequest(
        @NotBlank(message = "Reason cannot be blank")
        String reason,

        @NotNull(message = "Date cannot be null")
        LocalDate date,

        @NotNull(message = "MenuItem ID cannot be null")
        Long menuItemId
) {}
