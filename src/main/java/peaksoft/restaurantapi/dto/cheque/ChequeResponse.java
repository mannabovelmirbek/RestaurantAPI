package peaksoft.restaurantapi.dto.cheque;

import lombok.Builder;
import peaksoft.restaurantapi.dto.menuitem.MenuItemResponse;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Builder
public record ChequeResponse(
        Long id,
        String waiterFullName,
        List<MenuItemResponse> items,
        BigDecimal averagePrice,
        Double servicePercent,
        BigDecimal grandTotal,
        LocalDate createdAt
) {
}
