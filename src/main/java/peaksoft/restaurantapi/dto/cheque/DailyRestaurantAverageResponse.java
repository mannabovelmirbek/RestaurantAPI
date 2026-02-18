package peaksoft.restaurantapi.dto.cheque;

import java.math.BigDecimal;
import java.time.LocalDate;

public record DailyRestaurantAverageResponse(
        Long restaurantId,
        String restaurantName,
        LocalDate date,
        BigDecimal averageAmount
) {
}
