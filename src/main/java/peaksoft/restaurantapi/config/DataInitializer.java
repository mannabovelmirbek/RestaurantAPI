package peaksoft.restaurantapi.config;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import peaksoft.restaurantapi.entity.User;
import peaksoft.restaurantapi.enums.Role;
import peaksoft.restaurantapi.repository.UserRepo;

import java.time.LocalDate;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepo userRepo;

    @Override
    public void run(String... args) {
        if (!userRepo.existsByEmail("admin@gmail.com")) {
            User admin = new User();
            admin.setFirstName("Admin");
            admin.setLastName("Adminov");
            admin.setDateOfBirth(LocalDate.of(2004, 3, 23));
            admin.setEmail("admin@gmail.com");
            admin.setPassword("admin12345");
            admin.setPhoneNumber("+9965551712004");
            admin.setRole(Role.ADMIN);
            admin.setExperience(10);
            admin.setIsAccepted(true);
            userRepo.save(admin);
        }
    }
}
