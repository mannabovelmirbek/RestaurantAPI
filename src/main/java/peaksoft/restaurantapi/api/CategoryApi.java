package peaksoft.restaurantapi.api;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import peaksoft.restaurantapi.dto.SimpleResponse;
import peaksoft.restaurantapi.dto.category.CategoryRequest;
import peaksoft.restaurantapi.dto.category.CategoryResponse;
import peaksoft.restaurantapi.dto.category.CategoryWithSubsResponse;
import peaksoft.restaurantapi.dto.subcategory.SubcategoryResponse;
import peaksoft.restaurantapi.service.CategorySer;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryApi {

    private final CategorySer categorySer;

    @PostMapping
    public SimpleResponse create(@Valid @RequestBody CategoryRequest request) {
        return categorySer.create(request);
    }

    @GetMapping
    public List<CategoryResponse> getAll() {
        return categorySer.getAll();
    }

    @GetMapping("/{id}")
    public CategoryResponse getById(@PathVariable Long id) {
        return categorySer.getById(id);
    }

    @GetMapping("/{id}/with-subcategories")
    public CategoryWithSubsResponse getWithSubcategories(@PathVariable Long id) {
        return categorySer.getWithSubcategories(id);
    }

    @GetMapping("/grouped")
    public Map<String, List<SubcategoryResponse>> getAllGrouped() {
        return categorySer.getAllSubcategoriesGroupedByCategory();
    }

    @PutMapping("/{id}")
    public SimpleResponse update(@PathVariable Long id, @Valid @RequestBody CategoryRequest request) {
        return categorySer.update(id, request);
    }

    @DeleteMapping("/{id}")
    public SimpleResponse delete(@PathVariable Long id) {
        return categorySer.delete(id);
    }
}
