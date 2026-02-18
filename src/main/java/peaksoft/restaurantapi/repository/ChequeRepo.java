package peaksoft.restaurantapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import peaksoft.restaurantapi.entity.Cheque;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface ChequeRepo extends JpaRepository<Cheque, Long> {

    List<Cheque> findByWaiterIdAndCreatedAt(Long waiterId, LocalDate date);

    List<Cheque> findByRestaurantIdAndCreatedAt(Long restaurantId, LocalDate date);

    @Query("SELECT SUM(c.priceAverage) FROM Cheque c WHERE c.waiter.id = :waiterId AND c.createdAt = :date")
    BigDecimal sumByWaiterAndDate(@Param("waiterId") Long waiterId, @Param("date") LocalDate date);

    @Query("SELECT AVG(c.priceAverage) FROM Cheque c WHERE c.restaurant.id = :restaurantId AND c.createdAt = :date")
    BigDecimal avgByRestaurantAndDate(@Param("restaurantId") Long restaurantId, @Param("date") LocalDate date);
}
