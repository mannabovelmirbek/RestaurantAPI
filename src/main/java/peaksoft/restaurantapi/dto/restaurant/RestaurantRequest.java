package peaksoft.restaurantapi.dto.restaurant;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record RestaurantRequest(
        @NotBlank(message = "Name cannot be blank")
        String name,

        @NotBlank(message = "Location cannot be blank")
        String location,

        @NotBlank(message = "Restaurant type cannot be blank")
        String restType,

        @NotBlank(message = "Service cannot be blank")
        String service,

        @NotNull(message = "Service percent cannot be null")
        @Min(value = 0, message = "Service percent cannot be negative")
        Double servicePercent
) {}
