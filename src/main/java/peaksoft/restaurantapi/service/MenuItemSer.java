package peaksoft.restaurantapi.service;

import peaksoft.restaurantapi.dto.SimpleResponse;
import peaksoft.restaurantapi.dto.menuitem.MenuItemRequest;
import peaksoft.restaurantapi.dto.menuitem.MenuItemResponse;

import java.util.List;

public interface MenuItemSer {
    SimpleResponse create(MenuItemRequest request);
    MenuItemResponse getById(Long id);
    List<MenuItemResponse> getAll();
    List<MenuItemResponse> globalSearch(String keyword);
    List<MenuItemResponse> getAllSortedByPriceAsc();
    List<MenuItemResponse> getAllSortedByPriceDesc();
    List<MenuItemResponse> filterByVegetarian(Boolean isVegetarian);
    SimpleResponse update(Long id, MenuItemRequest request);
    SimpleResponse delete(Long id);
}
