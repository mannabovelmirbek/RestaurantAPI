package peaksoft.restaurantapi.service;

import peaksoft.restaurantapi.dto.SimpleResponse;
import peaksoft.restaurantapi.dto.restaurant.RestaurantRequest;
import peaksoft.restaurantapi.dto.restaurant.RestaurantResponse;

import java.util.List;

public interface RestaurantSer {
    SimpleResponse create(RestaurantRequest request);
    RestaurantResponse getById(Long id);
    List<RestaurantResponse> getAll();
    SimpleResponse update(Long id, RestaurantRequest request);
    SimpleResponse delete(Long id);
}
