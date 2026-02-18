package peaksoft.restaurantapi.dto.restaurant;

public record RestaurantResponse(
        Long id,
        String name,
        String location,
        String restType,
        Integer numberOfEmployees,
        Integer availableSlots,
        String service,
        Double servicePercent,
        String vacancyStatus
) {}
