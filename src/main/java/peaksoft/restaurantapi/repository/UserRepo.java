package peaksoft.restaurantapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import peaksoft.restaurantapi.entity.User;
import peaksoft.restaurantapi.enums.Role;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepo extends JpaRepository<User, Long> {

     boolean existsByEmail(String email);

     Optional<User> findByEmail(String email);

     List<User> findByRestaurantId(Long restaurantId);

     @Query("SELECT COUNT(u) FROM User u WHERE u.restaurant.id = :restaurantId AND u.isAccepted = true")
     int countAcceptedEmployeesByRestaurantId(@Param("restaurantId") Long restaurantId);

     List<User> findByRoleAndIsAcceptedFalse(Role role);

     @Query("SELECT u FROM User u WHERE u.isAccepted = false AND u.restaurant IS NOT NULL")
     List<User> findPendingApplications();
}
