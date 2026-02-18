package peaksoft.restaurantapi.dto.user;

import jakarta.validation.constraints.*;
import peaksoft.restaurantapi.enums.Role;

import java.time.LocalDate;

public record UserCreateByAdminRequest(
        @NotBlank(message = "First name cannot be blank")
        String firstName,

        @NotBlank(message = "Last name cannot be blank")
        String lastName,

        @NotNull(message = "Date of birth cannot be null")
        LocalDate dateOfBirth,

        @NotBlank(message = "Email cannot be blank")
        @Email(message = "Invalid email format")
        String email,

        @NotBlank(message = "Password cannot be blank")
        @Size(min = 5, message = "Password must be more than 4 characters")
        String password,

        @NotBlank(message = "Phone number cannot be blank")
        @Pattern(regexp = "^\\+?[0-9]{10,15}$", message = "Invalid phone number format")
        String phoneNumber,

        @NotNull(message = "Role cannot be null")
        Role role,

        @NotNull(message = "Experience cannot be null")
        @Min(value = 0, message = "Experience cannot be negative")
        Integer experience,

        @NotNull(message = "Restaurant ID cannot be null")
        Long restaurantId
) {}
