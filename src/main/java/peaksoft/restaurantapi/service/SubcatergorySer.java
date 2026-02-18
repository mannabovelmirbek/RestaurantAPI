package peaksoft.restaurantapi.service;

import peaksoft.restaurantapi.dto.SimpleResponse;
import peaksoft.restaurantapi.dto.subcategory.SubcategoryRequest;
import peaksoft.restaurantapi.dto.subcategory.SubcategoryResponse;

import java.util.List;

public interface SubcatergorySer {
    SimpleResponse create(SubcategoryRequest request);
    SubcategoryResponse getById(Long id);
    List<SubcategoryResponse> getAll();
    List<SubcategoryResponse> getByCategoryId(Long categoryId);
    SimpleResponse update(Long id, SubcategoryRequest request);
    SimpleResponse delete(Long id);
}
