package peaksoft.restaurantapi.service.serviceImpl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import peaksoft.restaurantapi.dto.SimpleResponse;
import peaksoft.restaurantapi.dto.user.UserApplicationRequest;
import peaksoft.restaurantapi.dto.user.UserCreateByAdminRequest;
import peaksoft.restaurantapi.dto.user.UserResponse;
import peaksoft.restaurantapi.dto.user.UserUpdateRequest;
import peaksoft.restaurantapi.entity.Restaurant;
import peaksoft.restaurantapi.entity.User;
import peaksoft.restaurantapi.enums.Role;
import peaksoft.restaurantapi.exceptions.BadRequestException;
import peaksoft.restaurantapi.exceptions.NotFoundException;
import peaksoft.restaurantapi.repository.RestaurantRepo;
import peaksoft.restaurantapi.repository.UserRepo;
import peaksoft.restaurantapi.service.UserSer;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class UserSerImpl implements UserSer {

    private static final int MAX_EMPLOYEES = 15;

    private final UserRepo userRepo;
    private final RestaurantRepo restaurantRepo;

    @Override
    public SimpleResponse createByAdmin(UserCreateByAdminRequest request) {
        if (userRepo.existsByEmail(request.email()))
            throw new BadRequestException("Email already exists: " + request.email());
        Restaurant restaurant = restaurantRepo.findById(request.restaurantId())
                .orElseThrow(() -> new NotFoundException("Restaurant not found with id: " + request.restaurantId()));
        if (userRepo.countAcceptedEmployeesByRestaurantId(restaurant.getId()) >= MAX_EMPLOYEES)
            throw new BadRequestException("Restaurant has reached maximum employees (15). No vacancies.");
        validateAgeAndExperience(request.role(), request.dateOfBirth(), request.experience());
        User user = new User();
        user.setFirstName(request.firstName()); user.setLastName(request.lastName());
        user.setDateOfBirth(request.dateOfBirth()); user.setEmail(request.email());
        user.setPassword(request.password()); user.setPhoneNumber(request.phoneNumber());
        user.setRole(request.role()); user.setExperience(request.experience());
        user.setIsAccepted(true); user.setRestaurant(restaurant);
        userRepo.save(user);
        return SimpleResponse.builder()
                .httpStatus(HttpStatus.CREATED)
                .message(String.format("User with id: %d is successfully created", user.getId()))
                .build();
    }

    @Override
    public UserResponse applyToRestaurant(Long restaurantId, UserApplicationRequest request) {
        if (userRepo.existsByEmail(request.email()))
            throw new BadRequestException("Email already exists: " + request.email());
        Restaurant restaurant = restaurantRepo.findById(restaurantId)
                .orElseThrow(() -> new NotFoundException("Restaurant not found with id: " + restaurantId));
        validateAgeAndExperience(request.role(), request.dateOfBirth(), request.experience());
        User user = new User();
        user.setFirstName(request.firstName()); user.setLastName(request.lastName());
        user.setDateOfBirth(request.dateOfBirth()); user.setEmail(request.email());
        user.setPassword(request.password()); user.setPhoneNumber(request.phoneNumber());
        user.setRole(request.role()); user.setExperience(request.experience());
        user.setIsAccepted(false); user.setRestaurant(restaurant);
        userRepo.save(user);
        return toResponse(user);
    }

    @Override
    public SimpleResponse acceptApplication(Long userId, Long restaurantId) {
        User user = findById(userId);
        Restaurant restaurant = restaurantRepo.findById(restaurantId)
                .orElseThrow(() -> new NotFoundException("Restaurant not found with id: " + restaurantId));
        if (userRepo.countAcceptedEmployeesByRestaurantId(restaurantId) >= MAX_EMPLOYEES)
            throw new BadRequestException("Restaurant is full. No vacancies available.");
        user.setIsAccepted(true);
        user.setRestaurant(restaurant);
        userRepo.save(user);
        return SimpleResponse.builder()
                .httpStatus(HttpStatus.OK)
                .message(String.format("User with id: %d is accepted to restaurant", userId))
                .build();
    }

    @Override
    public SimpleResponse rejectApplication(Long userId) {
        User user = findById(userId);
        if (user.getIsAccepted())
            throw new BadRequestException("Cannot reject an already accepted employee.");
        userRepo.deleteById(userId);
        return SimpleResponse.builder()
                .httpStatus(HttpStatus.OK)
                .message(String.format("User with id: %d application is rejected and deleted", userId))
                .build();
    }

    @Override
    public UserResponse getById(Long id) {
        return toResponse(findById(id));
    }

    @Override
    public List<UserResponse> getAll() {
        return userRepo.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Override
    public List<UserResponse> getPendingApplications() {
        return userRepo.findPendingApplications().stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Override
    public SimpleResponse update(Long id, UserUpdateRequest request) {
        User user = findById(id);
        if (!user.getEmail().equals(request.email()) && userRepo.existsByEmail(request.email()))
            throw new BadRequestException("Email already exists: " + request.email());
        validateAgeAndExperience(user.getRole(), request.dateOfBirth(), request.experience());
        user.setFirstName(request.firstName()); user.setLastName(request.lastName());
        user.setDateOfBirth(request.dateOfBirth()); user.setEmail(request.email());
        user.setPhoneNumber(request.phoneNumber()); user.setExperience(request.experience());
        userRepo.save(user);
        return SimpleResponse.builder()
                .httpStatus(HttpStatus.OK)
                .message(String.format("User with id: %d is successfully updated", id))
                .build();
    }

    @Override
    public SimpleResponse delete(Long id) {
        findById(id);
        userRepo.deleteById(id);
        return SimpleResponse.builder()
                .httpStatus(HttpStatus.OK)
                .message(String.format("User with id: %d is successfully deleted", id))
                .build();
    }

    private User findById(Long id) {
        return userRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found with id: " + id));
    }

    private void validateAgeAndExperience(Role role, LocalDate dateOfBirth, Integer experience) {
        int age = Period.between(dateOfBirth, LocalDate.now()).getYears();
        if (role == Role.CHEF) {
            if (age < 25 || age > 45)
                throw new BadRequestException("Chef must be between 25 and 45 years old. Current age: " + age);
            if (experience < 2)
                throw new BadRequestException("Chef must have at least 2 years of experience.");
        } else if (role == Role.WAITER) {
            if (age < 18 || age > 30)
                throw new BadRequestException("Waiter must be between 18 and 30 years old. Current age: " + age);
            if (experience < 1)
                throw new BadRequestException("Waiter must have at least 1 year of experience.");
        }
    }

    private UserResponse toResponse(User u) {
        return new UserResponse(
                u.getId(), u.getFirstName(), u.getLastName(), u.getDateOfBirth(),
                u.getEmail(), u.getPhoneNumber(), u.getRole(), u.getExperience(), u.getIsAccepted(),
                u.getRestaurant() != null ? u.getRestaurant().getId() : null,
                u.getRestaurant() != null ? u.getRestaurant().getName() : null
        );
    }
}
