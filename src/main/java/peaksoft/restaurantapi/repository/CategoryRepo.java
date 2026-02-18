package peaksoft.restaurantapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import peaksoft.restaurantapi.dto.category.CategoryResponse;
import peaksoft.restaurantapi.entity.Category;
import peaksoft.restaurantapi.entity.Restaurant;

import java.util.List;
import java.util.Optional;

public interface CategoryRepo extends JpaRepository<Category, Long> {

    @Query("SELECT new peaksoft.restaurantapi.dto.category.CategoryResponse(c.id, c.name) FROM Category c")
    List<CategoryResponse> getAllCategories();

    Optional<CategoryResponse> getCategoryById(Long id);
}
