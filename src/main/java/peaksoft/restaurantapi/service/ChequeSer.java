package peaksoft.restaurantapi.service;

import peaksoft.restaurantapi.dto.SimpleResponse;
import peaksoft.restaurantapi.dto.cheque.ChequeRequest;
import peaksoft.restaurantapi.dto.cheque.ChequeResponse;
import peaksoft.restaurantapi.dto.cheque.DailyRestaurantAverageResponse;
import peaksoft.restaurantapi.dto.cheque.DailyWaiterTotalResponse;

import java.time.LocalDate;
import java.util.List;

public interface ChequeSer {
    SimpleResponse create(ChequeRequest request);
    ChequeResponse getById(Long id);
    List<ChequeResponse> getAll();
    SimpleResponse update(Long id, ChequeRequest request);
    SimpleResponse delete(Long id);
    DailyWaiterTotalResponse getDailyTotalByWaiter(Long waiterId, LocalDate date);
    DailyRestaurantAverageResponse getDailyAverageByRestaurant(Long restaurantId, LocalDate date);
}
