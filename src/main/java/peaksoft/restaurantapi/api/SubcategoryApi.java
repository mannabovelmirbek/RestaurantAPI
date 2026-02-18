package peaksoft.restaurantapi.api;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import peaksoft.restaurantapi.dto.SimpleResponse;
import peaksoft.restaurantapi.dto.subcategory.SubcategoryRequest;
import peaksoft.restaurantapi.dto.subcategory.SubcategoryResponse;
import peaksoft.restaurantapi.service.SubcatergorySer;

import java.util.List;

@RestController
@RequestMapping("/api/subcategories")
@RequiredArgsConstructor
public class SubcategoryApi {

    private final SubcatergorySer subcatergorySer;

    @PostMapping
    public SimpleResponse create(@Valid @RequestBody SubcategoryRequest request) {
        return subcatergorySer.create(request);
    }

    @GetMapping
    public List<SubcategoryResponse> getAll() {
        return subcatergorySer.getAll();
    }

    @GetMapping("/{id}")
    public SubcategoryResponse getById(@PathVariable Long id) {
        return subcatergorySer.getById(id);
    }

    @GetMapping("/by-category/{categoryId}")
    public List<SubcategoryResponse> getByCategoryId(@PathVariable Long categoryId) {
        return subcatergorySer.getByCategoryId(categoryId);
    }

    @PutMapping("/{id}")
    public SimpleResponse update(@PathVariable Long id, @Valid @RequestBody SubcategoryRequest request) {
        return subcatergorySer.update(id, request);
    }

    @DeleteMapping("/{id}")
    public SimpleResponse delete(@PathVariable Long id) {
        return subcatergorySer.delete(id);
    }
}
