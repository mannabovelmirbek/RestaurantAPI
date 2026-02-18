package peaksoft.restaurantapi.service.serviceImpl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import peaksoft.restaurantapi.dto.SimpleResponse;
import peaksoft.restaurantapi.dto.subcategory.SubcategoryRequest;
import peaksoft.restaurantapi.dto.subcategory.SubcategoryResponse;
import peaksoft.restaurantapi.entity.Category;
import peaksoft.restaurantapi.entity.Subcategory;
import peaksoft.restaurantapi.exceptions.NotFoundException;
import peaksoft.restaurantapi.repository.CategoryRepo;
import peaksoft.restaurantapi.repository.SubcategoryRepo;
import peaksoft.restaurantapi.service.SubcatergorySer;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class SubcategorySerImpl implements SubcatergorySer {

    private final SubcategoryRepo subcategoryRepo;
    private final CategoryRepo categoryRepo;

    @Override
    public SimpleResponse create(SubcategoryRequest request) {
        Category category = categoryRepo.findById(request.categoryId())
                .orElseThrow(() -> new NotFoundException("Category not found with id: " + request.categoryId()));
        Subcategory subcategory = new Subcategory();
        subcategory.setName(request.name());
        subcategory.setCategory(category);
        subcategoryRepo.save(subcategory);
        return SimpleResponse.builder()
                .httpStatus(HttpStatus.CREATED)
                .message(String.format("Subcategory with id: %d is successfully saved", subcategory.getId()))
                .build();
    }

    @Override
    public SubcategoryResponse getById(Long id) {
        Subcategory s = subcategoryRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("Subcategory not found with id: " + id));
        return toResponse(s);
    }

    @Override
    public List<SubcategoryResponse> getAll() {
        return subcategoryRepo.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Override
    public List<SubcategoryResponse> getByCategoryId(Long categoryId) {
        categoryRepo.findById(categoryId)
                .orElseThrow(() -> new NotFoundException("Category not found with id: " + categoryId));
        return subcategoryRepo.findByCategoryIdOrderByNameAsc(categoryId).stream()
                .map(this::toResponse).collect(Collectors.toList());
    }

    @Override
    public SimpleResponse update(Long id, SubcategoryRequest request) {
        Subcategory subcategory = subcategoryRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("Subcategory not found with id: " + id));
        Category category = categoryRepo.findById(request.categoryId())
                .orElseThrow(() -> new NotFoundException("Category not found with id: " + request.categoryId()));
        subcategory.setName(request.name());
        subcategory.setCategory(category);
        subcategoryRepo.save(subcategory);
        return SimpleResponse.builder()
                .httpStatus(HttpStatus.OK)
                .message(String.format("Subcategory with id: %d is successfully updated", id))
                .build();
    }

    @Override
    public SimpleResponse delete(Long id) {
        if (!subcategoryRepo.existsById(id))
            throw new NotFoundException("Subcategory not found with id: " + id);
        subcategoryRepo.deleteById(id);
        return SimpleResponse.builder()
                .httpStatus(HttpStatus.OK)
                .message(String.format("Subcategory with id: %d is successfully deleted", id))
                .build();
    }

    private SubcategoryResponse toResponse(Subcategory s) {
        return new SubcategoryResponse(s.getId(), s.getName(), s.getCategory().getId(), s.getCategory().getName());
    }
}
