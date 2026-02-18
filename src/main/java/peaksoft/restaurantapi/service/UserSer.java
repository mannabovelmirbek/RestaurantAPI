package peaksoft.restaurantapi.service;

import peaksoft.restaurantapi.dto.SimpleResponse;
import peaksoft.restaurantapi.dto.user.UserApplicationRequest;
import peaksoft.restaurantapi.dto.user.UserCreateByAdminRequest;
import peaksoft.restaurantapi.dto.user.UserResponse;
import peaksoft.restaurantapi.dto.user.UserUpdateRequest;

import java.util.List;

public interface UserSer {
    SimpleResponse createByAdmin(UserCreateByAdminRequest request);
    UserResponse applyToRestaurant(Long restaurantId, UserApplicationRequest request);
    SimpleResponse acceptApplication(Long userId, Long restaurantId);
    SimpleResponse rejectApplication(Long userId);
    UserResponse getById(Long id);
    List<UserResponse> getAll();
    List<UserResponse> getPendingApplications();
    SimpleResponse update(Long id, UserUpdateRequest request);
    SimpleResponse delete(Long id);
}
