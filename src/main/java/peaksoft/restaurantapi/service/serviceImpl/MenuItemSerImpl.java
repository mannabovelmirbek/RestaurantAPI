package peaksoft.restaurantapi.service.serviceImpl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import peaksoft.restaurantapi.dto.SimpleResponse;
import peaksoft.restaurantapi.dto.menuitem.MenuItemRequest;
import peaksoft.restaurantapi.dto.menuitem.MenuItemResponse;
import peaksoft.restaurantapi.entity.MenuItem;
import peaksoft.restaurantapi.entity.Restaurant;
import peaksoft.restaurantapi.entity.Subcategory;
import peaksoft.restaurantapi.exceptions.NotFoundException;
import peaksoft.restaurantapi.repository.MenuItemRepo;
import peaksoft.restaurantapi.repository.RestaurantRepo;
import peaksoft.restaurantapi.repository.SubcategoryRepo;
import peaksoft.restaurantapi.service.MenuItemSer;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class MenuItemSerImpl implements MenuItemSer {

    private final MenuItemRepo menuItemRepo;
    private final SubcategoryRepo subcategoryRepo;
    private final RestaurantRepo restaurantRepo;

    @Override
    public SimpleResponse create(MenuItemRequest request) {
        Subcategory subcategory = subcategoryRepo.findById(request.subcategoryId())
                .orElseThrow(() -> new NotFoundException("Subcategory not found with id: " + request.subcategoryId()));
        Restaurant restaurant = restaurantRepo.findById(request.restaurantId())
                .orElseThrow(() -> new NotFoundException("Restaurant not found with id: " + request.restaurantId()));
        MenuItem menuItem = new MenuItem();
        menuItem.setName(request.name());
        menuItem.setImage(request.image());
        menuItem.setPrice(request.price());
        menuItem.setDescription(request.description());
        menuItem.setIsVegetarian(request.isVegetarian());
        menuItem.setSubcategory(subcategory);
        menuItem.setRestaurant(restaurant);
        menuItemRepo.save(menuItem);
        return SimpleResponse.builder()
                .httpStatus(HttpStatus.CREATED)
                .message(String.format("MenuItem with id: %d is successfully saved", menuItem.getId()))
                .build();
    }

    @Override
    public MenuItemResponse getById(Long id) {
        return toResponse(findById(id));
    }

    @Override
    public List<MenuItemResponse> getAll() {
        return menuItemRepo.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Override
    public List<MenuItemResponse> globalSearch(String keyword) {
        return menuItemRepo.globalSearch(keyword).stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Override
    public List<MenuItemResponse> getAllSortedByPriceAsc() {
        return menuItemRepo.findAllByOrderByPriceAsc().stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Override
    public List<MenuItemResponse> getAllSortedByPriceDesc() {
        return menuItemRepo.findAllByOrderByPriceDesc().stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Override
    public List<MenuItemResponse> filterByVegetarian(Boolean isVegetarian) {
        return menuItemRepo.findByIsVegetarian(isVegetarian).stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Override
    public SimpleResponse update(Long id, MenuItemRequest request) {
        MenuItem menuItem = findById(id);
        Subcategory subcategory = subcategoryRepo.findById(request.subcategoryId())
                .orElseThrow(() -> new NotFoundException("Subcategory not found with id: " + request.subcategoryId()));
        Restaurant restaurant = restaurantRepo.findById(request.restaurantId())
                .orElseThrow(() -> new NotFoundException("Restaurant not found with id: " + request.restaurantId()));
        menuItem.setName(request.name());
        menuItem.setImage(request.image());
        menuItem.setPrice(request.price());
        menuItem.setDescription(request.description());
        menuItem.setIsVegetarian(request.isVegetarian());
        menuItem.setSubcategory(subcategory);
        menuItem.setRestaurant(restaurant);
        menuItemRepo.save(menuItem);
        return SimpleResponse.builder()
                .httpStatus(HttpStatus.OK)
                .message(String.format("MenuItem with id: %d is successfully updated", id))
                .build();
    }

    @Override
    public SimpleResponse delete(Long id) {
        findById(id);
        menuItemRepo.deleteById(id);
        return SimpleResponse.builder()
                .httpStatus(HttpStatus.OK)
                .message(String.format("MenuItem with id: %d is successfully deleted", id))
                .build();
    }

    private MenuItem findById(Long id) {
        return menuItemRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("MenuItem not found with id: " + id));
    }

    private MenuItemResponse toResponse(MenuItem m) {
        return new MenuItemResponse(
                m.getId(), m.getName(), m.getImage(), m.getPrice(), m.getDescription(), m.getIsVegetarian(),
                m.getSubcategory().getId(), m.getSubcategory().getName(),
                m.getSubcategory().getCategory().getId(), m.getSubcategory().getCategory().getName(),
                m.getRestaurant().getId(), m.getRestaurant().getName()
        );
    }
}
