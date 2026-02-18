package peaksoft.restaurantapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import peaksoft.restaurantapi.entity.Subcategory;

import java.util.List;

@Repository
public interface SubcategoryRepo extends JpaRepository<Subcategory, Long> {

    List<Subcategory> findByCategoryIdOrderByNameAsc(Long categoryId);

    List<Subcategory> findAllByOrderByCategoryNameAscNameAsc();
}
