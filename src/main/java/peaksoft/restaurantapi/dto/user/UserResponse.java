package peaksoft.restaurantapi.dto.user;

import peaksoft.restaurantapi.enums.Role;

import java.time.LocalDate;

public record UserResponse(
        Long id,
        String firstName,
        String lastName,
        LocalDate dateOfBirth,
        String email,
        String phoneNumber,
        Role role,
        Integer experience,
        Boolean isAccepted,
        Long restaurantId,
        String restaurantName
) {}
