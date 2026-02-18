package peaksoft.restaurantapi.api;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import peaksoft.restaurantapi.dto.SimpleResponse;
import peaksoft.restaurantapi.dto.restaurant.RestaurantRequest;
import peaksoft.restaurantapi.dto.restaurant.RestaurantResponse;
import peaksoft.restaurantapi.service.RestaurantSer;

import java.util.List;

@RestController
@RequestMapping("/api/restaurants")
@RequiredArgsConstructor
public class RestaurantApi {

    private final RestaurantSer restaurantSer;

    @PostMapping
    public SimpleResponse create(@Valid @RequestBody RestaurantRequest request) {
        return restaurantSer.create(request);
    }

    @GetMapping
    public List<RestaurantResponse> getAll() {
        return restaurantSer.getAll();
    }

    @GetMapping("/{id}")
    public RestaurantResponse getById(@PathVariable Long id) {
        return restaurantSer.getById(id);
    }

    @PutMapping("/{id}")
    public SimpleResponse update(@PathVariable Long id, @Valid @RequestBody RestaurantRequest request) {
        return restaurantSer.update(id, request);
    }

    @DeleteMapping("/{id}")
    public SimpleResponse delete(@PathVariable Long id) {
        return restaurantSer.delete(id);
    }
}
