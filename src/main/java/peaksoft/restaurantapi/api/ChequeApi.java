package peaksoft.restaurantapi.api;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import peaksoft.restaurantapi.dto.SimpleResponse;
import peaksoft.restaurantapi.dto.cheque.ChequeRequest;
import peaksoft.restaurantapi.dto.cheque.ChequeResponse;
import peaksoft.restaurantapi.dto.cheque.DailyRestaurantAverageResponse;
import peaksoft.restaurantapi.dto.cheque.DailyWaiterTotalResponse;
import peaksoft.restaurantapi.service.ChequeSer;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/cheques")
@RequiredArgsConstructor
public class ChequeApi {

    private final ChequeSer chequeSer;

    @PostMapping
    public SimpleResponse create(@Valid @RequestBody ChequeRequest request) {
        return chequeSer.create(request);
    }

    @GetMapping
    public List<ChequeResponse> getAll() {
        return chequeSer.getAll();
    }

    @GetMapping("/{id}")
    public ChequeResponse getById(@PathVariable Long id) {
        return chequeSer.getById(id);
    }

    @PutMapping("/{id}")
    public SimpleResponse update(@PathVariable Long id, @Valid @RequestBody ChequeRequest request) {
        return chequeSer.update(id, request);
    }

    @DeleteMapping("/{id}")
    public SimpleResponse delete(@PathVariable Long id) {
        return chequeSer.delete(id);
    }

    @GetMapping("/waiter/{waiterId}/daily-total")
    public DailyWaiterTotalResponse getDailyTotalByWaiter(
            @PathVariable Long waiterId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return chequeSer.getDailyTotalByWaiter(waiterId, date);
    }

    @GetMapping("/restaurant/{restaurantId}/daily-average")
    public DailyRestaurantAverageResponse getDailyAverageByRestaurant(
            @PathVariable Long restaurantId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return chequeSer.getDailyAverageByRestaurant(restaurantId, date);
    }
}
