package peaksoft.restaurantapi.service.serviceImpl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import peaksoft.restaurantapi.dto.SimpleResponse;
import peaksoft.restaurantapi.dto.restaurant.RestaurantRequest;
import peaksoft.restaurantapi.dto.restaurant.RestaurantResponse;
import peaksoft.restaurantapi.entity.Restaurant;
import peaksoft.restaurantapi.exceptions.NotFoundException;
import peaksoft.restaurantapi.repository.RestaurantRepo;
import peaksoft.restaurantapi.repository.UserRepo;
import peaksoft.restaurantapi.service.RestaurantSer;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class RestaurantSerImpl implements RestaurantSer {

    private static final int MAX_EMPLOYEES = 15;

    private final RestaurantRepo restaurantRepo;
    private final UserRepo userRepo;

    @Override
    public SimpleResponse create(RestaurantRequest request) {
        Restaurant restaurant = new Restaurant();
        restaurant.setName(request.name());
        restaurant.setLocation(request.location());
        restaurant.setRestType(request.restType());
        restaurant.setNumberOfEmployees(0);
        restaurant.setService(request.service());
        restaurant.setServicePercent(request.servicePercent());
        restaurantRepo.save(restaurant);
        return SimpleResponse.builder()
                .httpStatus(HttpStatus.CREATED)
                .message(String.format("Restaurant with id: %d is successfully saved", restaurant.getId()))
                .build();
    }

    @Override
    public RestaurantResponse getById(Long id) {
        Restaurant r = restaurantRepo.findById(id)
                .orElseThrow(() -> new NotFoundException(String.format("Restaurant with id: %d is not found", id)));
        return toResponse(r);
    }

    @Override
    public List<RestaurantResponse> getAll() {
        return restaurantRepo.getAllRestaurants().stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public SimpleResponse update(Long id, RestaurantRequest request) {
        Restaurant restaurant = restaurantRepo.findById(id)
                .orElseThrow(() -> new NotFoundException(String.format("Restaurant with id: %d is not found", id)));
        restaurant.setName(request.name());
        restaurant.setLocation(request.location());
        restaurant.setRestType(request.restType());
        restaurant.setService(request.service());
        restaurant.setServicePercent(request.servicePercent());
        restaurantRepo.save(restaurant);
        return SimpleResponse.builder()
                .httpStatus(HttpStatus.OK)
                .message(String.format("Restaurant with id: %d is successfully updated", restaurant.getId()))
                .build();
    }

    @Override
    public SimpleResponse delete(Long id) {
        if (!restaurantRepo.existsById(id))
            throw new NotFoundException(String.format("Restaurant with id: %d is not found", id));
        restaurantRepo.deleteById(id);
        return SimpleResponse.builder()
                .httpStatus(HttpStatus.OK)
                .message(String.format("Restaurant with id: %d is successfully deleted", id))
                .build();
    }

    private RestaurantResponse toResponse(Restaurant r) {
        int currentEmployees = userRepo.countAcceptedEmployeesByRestaurantId(r.getId());
        int availableSlots = MAX_EMPLOYEES - currentEmployees;
        String vacancyStatus = availableSlots > 0 ? "Open: " + availableSlots + " slots" : "No vacancy";
        return new RestaurantResponse(
                r.getId(), r.getName(), r.getLocation(), r.getRestType(),
                currentEmployees, availableSlots, r.getService(), r.getServicePercent(), vacancyStatus
        );
    }
}
