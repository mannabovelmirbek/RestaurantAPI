package peaksoft.restaurantapi.api;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import peaksoft.restaurantapi.dto.SimpleResponse;
import peaksoft.restaurantapi.dto.menuitem.MenuItemRequest;
import peaksoft.restaurantapi.dto.menuitem.MenuItemResponse;
import peaksoft.restaurantapi.service.MenuItemSer;

import java.util.List;

@RestController
@RequestMapping("/api/menu-items")
@RequiredArgsConstructor
public class MenuItemApi {

    private final MenuItemSer menuItemSer;

    @PostMapping
    public SimpleResponse create(@Valid @RequestBody MenuItemRequest request) {
        return menuItemSer.create(request);
    }

    @GetMapping("/{id}")
    public MenuItemResponse getById(@PathVariable Long id) {
        return menuItemSer.getById(id);
    }

    @GetMapping
    public List<MenuItemResponse> getAll(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String sort,
            @RequestParam(required = false) Boolean vegetarian) {
        if (search != null && !search.isEmpty()) return menuItemSer.globalSearch(search);
        if (sort != null) {
            if (sort.equalsIgnoreCase("asc")) return menuItemSer.getAllSortedByPriceAsc();
            if (sort.equalsIgnoreCase("desc")) return menuItemSer.getAllSortedByPriceDesc();
        }
        if (vegetarian != null) return menuItemSer.filterByVegetarian(vegetarian);
        return menuItemSer.getAll();
    }

    @PutMapping("/{id}")
    public SimpleResponse update(@PathVariable Long id, @Valid @RequestBody MenuItemRequest request) {
        return menuItemSer.update(id, request);
    }

    @DeleteMapping("/{id}")
    public SimpleResponse delete(@PathVariable Long id) {
        return menuItemSer.delete(id);
    }
}
