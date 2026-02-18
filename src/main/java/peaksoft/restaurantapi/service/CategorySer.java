package peaksoft.restaurantapi.service;

import peaksoft.restaurantapi.dto.SimpleResponse;
import peaksoft.restaurantapi.dto.category.CategoryRequest;
import peaksoft.restaurantapi.dto.category.CategoryResponse;
import peaksoft.restaurantapi.dto.category.CategoryWithSubsResponse;
import peaksoft.restaurantapi.dto.subcategory.SubcategoryResponse;

import java.util.List;
import java.util.Map;

public interface CategorySer {
    SimpleResponse create(CategoryRequest request);
    CategoryResponse getById(Long id);
    List<CategoryResponse> getAll();
    SimpleResponse update(Long id, CategoryRequest request);
    SimpleResponse delete(Long id);
    CategoryWithSubsResponse getWithSubcategories(Long id);
    Map<String, List<SubcategoryResponse>> getAllSubcategoriesGroupedByCategory();
}
