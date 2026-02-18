package peaksoft.restaurantapi.service.serviceImpl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import peaksoft.restaurantapi.dto.SimpleResponse;
import peaksoft.restaurantapi.dto.category.CategoryRequest;
import peaksoft.restaurantapi.dto.category.CategoryResponse;
import peaksoft.restaurantapi.dto.category.CategoryWithSubsResponse;
import peaksoft.restaurantapi.dto.subcategory.SubcategoryResponse;
import peaksoft.restaurantapi.entity.Category;
import peaksoft.restaurantapi.entity.Subcategory;
import peaksoft.restaurantapi.exceptions.NotFoundException;
import peaksoft.restaurantapi.repository.CategoryRepo;
import peaksoft.restaurantapi.repository.SubcategoryRepo;
import peaksoft.restaurantapi.service.CategorySer;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class CategorySerImpl implements CategorySer {

    private final CategoryRepo categoryRepo;
    private final SubcategoryRepo subcategoryRepo;

    @Override
    public SimpleResponse create(CategoryRequest request) {
        Category category = new Category();
        category.setName(request.name());
        categoryRepo.save(category);
        return SimpleResponse.builder()
                .httpStatus(HttpStatus.CREATED)
                .message(String.format("Category with id: %d is successfully saved", category.getId()))
                .build();
    }

    @Override
    public CategoryResponse getById(Long id) {
        Category category = categoryRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("Category not found with id: " + id));
        return new CategoryResponse(category.getId(), category.getName());
    }

    @Override
    public List<CategoryResponse> getAll() {
        return categoryRepo.getAllCategories();
    }

    @Override
    public SimpleResponse update(Long id, CategoryRequest request) {
        Category category = categoryRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("Category not found with id: " + id));
        category.setName(request.name());
        categoryRepo.save(category);
        return SimpleResponse.builder()
                .httpStatus(HttpStatus.OK)
                .message(String.format("Category with id: %d is successfully updated", category.getId()))
                .build();
    }

    @Override
    public SimpleResponse delete(Long id) {
        Category category = categoryRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("Category not found with id: " + id));
        categoryRepo.delete(category);
        return SimpleResponse.builder()
                .httpStatus(HttpStatus.OK)
                .message(String.format("Category with id: %d is successfully deleted", id))
                .build();
    }

    @Override
    public CategoryWithSubsResponse getWithSubcategories(Long id) {
        Category category = categoryRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("Category not found with id: " + id));
        List<SubcategoryResponse> subs = subcategoryRepo.findByCategoryIdOrderByNameAsc(id).stream()
                .map(s -> new SubcategoryResponse(s.getId(), s.getName(), s.getCategory().getId(), s.getCategory().getName()))
                .collect(Collectors.toList());
        return new CategoryWithSubsResponse(category.getId(), category.getName(), subs);
    }

    @Override
    public Map<String, List<SubcategoryResponse>> getAllSubcategoriesGroupedByCategory() {
        List<Subcategory> all = subcategoryRepo.findAllByOrderByCategoryNameAscNameAsc();
        Map<String, List<SubcategoryResponse>> grouped = new LinkedHashMap<>();
        for (Subcategory s : all) {
            SubcategoryResponse response = new SubcategoryResponse(
                    s.getId(), s.getName(), s.getCategory().getId(), s.getCategory().getName());
            grouped.computeIfAbsent(s.getCategory().getName(), k -> new ArrayList<>()).add(response);
        }
        return grouped;
    }
}
