package peaksoft.restaurantapi.api;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import peaksoft.restaurantapi.dto.SimpleResponse;
import peaksoft.restaurantapi.dto.user.UserApplicationRequest;
import peaksoft.restaurantapi.dto.user.UserCreateByAdminRequest;
import peaksoft.restaurantapi.dto.user.UserResponse;
import peaksoft.restaurantapi.dto.user.UserUpdateRequest;
import peaksoft.restaurantapi.service.UserSer;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserApi {

    private final UserSer userSer;

    @PostMapping("/admin/create")
    public SimpleResponse createByAdmin(@Valid @RequestBody UserCreateByAdminRequest request) {
        return userSer.createByAdmin(request);
    }

    @PostMapping("/apply/{restaurantId}")
    public UserResponse applyToRestaurant(@PathVariable Long restaurantId,
                                          @Valid @RequestBody UserApplicationRequest request) {
        return userSer.applyToRestaurant(restaurantId, request);
    }

    @PatchMapping("/{userId}/accept")
    public SimpleResponse acceptApplication(@PathVariable Long userId,
                                            @RequestParam Long restaurantId) {
        return userSer.acceptApplication(userId, restaurantId);
    }

    @DeleteMapping("/{userId}/reject")
    public SimpleResponse rejectApplication(@PathVariable Long userId) {
        return userSer.rejectApplication(userId);
    }

    @GetMapping("/pending")
    public List<UserResponse> getPendingApplications() {
        return userSer.getPendingApplications();
    }

    @GetMapping
    public List<UserResponse> getAll() {
        return userSer.getAll();
    }

    @GetMapping("/{id}")
    public UserResponse getById(@PathVariable Long id) {
        return userSer.getById(id);
    }

    @PutMapping("/{id}")
    public SimpleResponse update(@PathVariable Long id, @Valid @RequestBody UserUpdateRequest request) {
        return userSer.update(id, request);
    }

    @DeleteMapping("/{id}")
    public SimpleResponse delete(@PathVariable Long id) {
        return userSer.delete(id);
    }
}
