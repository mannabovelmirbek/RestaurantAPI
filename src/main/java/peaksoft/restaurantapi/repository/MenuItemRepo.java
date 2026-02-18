package peaksoft.restaurantapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import peaksoft.restaurantapi.entity.MenuItem;

import java.util.List;

@Repository
public interface MenuItemRepo extends JpaRepository<MenuItem, Long> {

    @Query("SELECT m FROM MenuItem m " +
            "JOIN m.subcategory sc " +
            "JOIN sc.category c " +
            "WHERE LOWER(m.name) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "OR LOWER(sc.name) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "OR LOWER(c.name) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<MenuItem> globalSearch(@Param("keyword") String keyword);

    List<MenuItem> findAllByOrderByPriceAsc();

    List<MenuItem> findAllByOrderByPriceDesc();

    List<MenuItem> findByIsVegetarian(Boolean isVegetarian);

    List<MenuItem> findByRestaurantId(Long restaurantId);
}
