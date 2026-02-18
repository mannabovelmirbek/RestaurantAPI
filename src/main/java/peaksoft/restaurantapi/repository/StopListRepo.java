package peaksoft.restaurantapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import peaksoft.restaurantapi.entity.StopList;

import java.time.LocalDate;
import java.util.Optional;

@Repository
public interface StopListRepo extends JpaRepository<StopList, Long> {

    boolean existsByMenuItemIdAndDate(Long menuItemId, LocalDate date);

    Optional<StopList> findByMenuItemId(Long menuItemId);
}
