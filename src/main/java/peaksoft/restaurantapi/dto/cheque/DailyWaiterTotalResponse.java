package peaksoft.restaurantapi.dto.cheque;

import java.math.BigDecimal;
import java.time.LocalDate;

public record DailyWaiterTotalResponse(
        String waiterFullName,
        LocalDate date,
        BigDecimal totalAmount
) {}
