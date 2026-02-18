package peaksoft.restaurantapi.service.serviceImpl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import peaksoft.restaurantapi.dto.SimpleResponse;
import peaksoft.restaurantapi.dto.stoplist.StopListRequest;
import peaksoft.restaurantapi.dto.stoplist.StopListResponse;
import peaksoft.restaurantapi.entity.MenuItem;
import peaksoft.restaurantapi.entity.StopList;
import peaksoft.restaurantapi.exceptions.BadRequestException;
import peaksoft.restaurantapi.exceptions.NotFoundException;
import peaksoft.restaurantapi.repository.MenuItemRepo;
import peaksoft.restaurantapi.repository.StopListRepo;
import peaksoft.restaurantapi.service.StopListSer;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class StopListSerImpl implements StopListSer {

    private final StopListRepo stopListRepo;
    private final MenuItemRepo menuItemRepo;

    @Override
    public SimpleResponse create(StopListRequest request) {
        MenuItem menuItem = menuItemRepo.findById(request.menuItemId())
                .orElseThrow(() -> new NotFoundException("MenuItem not found with id: " + request.menuItemId()));
        if (stopListRepo.existsByMenuItemIdAndDate(request.menuItemId(), request.date()))
            throw new BadRequestException("StopList already exists for this menu item on this date.");
        StopList stopList = new StopList();
        stopList.setReason(request.reason());
        stopList.setDate(request.date());
        stopList.setMenuItem(menuItem);
        stopListRepo.save(stopList);
        return SimpleResponse.builder()
                .httpStatus(HttpStatus.CREATED)
                .message(String.format("StopList with id: %d is successfully saved", stopList.getId()))
                .build();
    }

    @Override
    public StopListResponse getById(Long id) {
        return toResponse(findById(id));
    }

    @Override
    public List<StopListResponse> getAll() {
        return stopListRepo.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Override
    public SimpleResponse update(Long id, StopListRequest request) {
        StopList stopList = findById(id);
        MenuItem menuItem = menuItemRepo.findById(request.menuItemId())
                .orElseThrow(() -> new NotFoundException("MenuItem not found with id: " + request.menuItemId()));
        boolean duplicate = stopListRepo.existsByMenuItemIdAndDate(request.menuItemId(), request.date())
                && !stopList.getMenuItem().getId().equals(request.menuItemId());
        if (duplicate) throw new BadRequestException("StopList already exists for this menu item on this date.");
        stopList.setReason(request.reason());
        stopList.setDate(request.date());
        stopList.setMenuItem(menuItem);
        stopListRepo.save(stopList);
        return SimpleResponse.builder()
                .httpStatus(HttpStatus.OK)
                .message(String.format("StopList with id: %d is successfully updated", id))
                .build();
    }

    @Override
    public SimpleResponse delete(Long id) {
        findById(id);
        stopListRepo.deleteById(id);
        return SimpleResponse.builder()
                .httpStatus(HttpStatus.OK)
                .message(String.format("StopList with id: %d is successfully deleted", id))
                .build();
    }

    private StopList findById(Long id) {
        return stopListRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("StopList not found with id: " + id));
    }

    private StopListResponse toResponse(StopList s) {
        return new StopListResponse(s.getId(), s.getReason(), s.getDate(),
                s.getMenuItem().getId(), s.getMenuItem().getName());
    }
}
