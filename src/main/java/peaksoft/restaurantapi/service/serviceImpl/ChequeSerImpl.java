package peaksoft.restaurantapi.service.serviceImpl;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import peaksoft.restaurantapi.dto.SimpleResponse;
import peaksoft.restaurantapi.dto.cheque.ChequeRequest;
import peaksoft.restaurantapi.dto.cheque.ChequeResponse;
import peaksoft.restaurantapi.dto.cheque.DailyRestaurantAverageResponse;
import peaksoft.restaurantapi.dto.cheque.DailyWaiterTotalResponse;
import peaksoft.restaurantapi.dto.menuitem.MenuItemResponse;
import peaksoft.restaurantapi.entity.Cheque;
import peaksoft.restaurantapi.entity.MenuItem;
import peaksoft.restaurantapi.entity.Restaurant;
import peaksoft.restaurantapi.entity.User;
import peaksoft.restaurantapi.enums.Role;
import peaksoft.restaurantapi.exceptions.BadRequestException;
import peaksoft.restaurantapi.exceptions.NotFoundException;
import peaksoft.restaurantapi.repository.ChequeRepo;
import peaksoft.restaurantapi.repository.MenuItemRepo;
import peaksoft.restaurantapi.repository.RestaurantRepo;
import peaksoft.restaurantapi.repository.UserRepo;
import peaksoft.restaurantapi.service.ChequeSer;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ChequeSerImpl implements ChequeSer {

    private final ChequeRepo chequeRepo;
    private final UserRepo userRepo;
    private final RestaurantRepo restaurantRepo;
    private final MenuItemRepo menuItemRepo;

    @Override
    public SimpleResponse create(ChequeRequest request) {
        User waiter = userRepo.findById(request.waiterId())
                .orElseThrow(() -> new NotFoundException("User not found with id: " + request.waiterId()));
        if (waiter.getRole() != Role.ADMIN && waiter.getRole() != Role.WAITER)
            throw new BadRequestException("Only Admin or Waiter can create cheques.");
        Restaurant restaurant = restaurantRepo.findById(request.restaurantId())
                .orElseThrow(() -> new NotFoundException("Restaurant not found with id: " + request.restaurantId()));
        List<MenuItem> menuItems = request.menuItemIds().stream()
                .map(id -> menuItemRepo.findById(id)
                        .orElseThrow(() -> new NotFoundException("MenuItem not found with id: " + id)))
                .collect(Collectors.toList());
        BigDecimal totalPrice = menuItems.stream().map(MenuItem::getPrice).reduce(BigDecimal.ZERO, BigDecimal::add);
        Cheque cheque = new Cheque();
        cheque.setWaiter(waiter);
        cheque.setRestaurant(restaurant);
        cheque.setMenuItems(menuItems);
        cheque.setPriceAverage(totalPrice);
        cheque.setCreatedAt(LocalDate.now());
        chequeRepo.save(cheque);
        return SimpleResponse.builder()
                .httpStatus(HttpStatus.CREATED)
                .message(String.format("Cheque with id: %d is successfully saved", cheque.getId()))
                .build();
    }

    @Override
    public ChequeResponse getById(Long id) {
        return toResponse(findById(id));
    }

    @Override
    public List<ChequeResponse> getAll() {
        return chequeRepo.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Override
    public SimpleResponse update(Long id, ChequeRequest request) {
        Cheque cheque = findById(id);
        User waiter = userRepo.findById(request.waiterId())
                .orElseThrow(() -> new NotFoundException("User not found with id: " + request.waiterId()));
        if (waiter.getRole() != Role.ADMIN && waiter.getRole() != Role.WAITER)
            throw new BadRequestException("Only Admin or Waiter can be assigned to cheques.");
        Restaurant restaurant = restaurantRepo.findById(request.restaurantId())
                .orElseThrow(() -> new NotFoundException("Restaurant not found with id: " + request.restaurantId()));
        List<MenuItem> menuItems = request.menuItemIds().stream()
                .map(mId -> menuItemRepo.findById(mId)
                        .orElseThrow(() -> new NotFoundException("MenuItem not found with id: " + mId)))
                .collect(Collectors.toList());
        BigDecimal totalPrice = menuItems.stream().map(MenuItem::getPrice).reduce(BigDecimal.ZERO, BigDecimal::add);
        cheque.setWaiter(waiter); cheque.setRestaurant(restaurant);
        cheque.setMenuItems(menuItems); cheque.setPriceAverage(totalPrice);
        chequeRepo.save(cheque);
        return SimpleResponse.builder()
                .httpStatus(HttpStatus.OK)
                .message(String.format("Cheque with id: %d is successfully updated", id))
                .build();
    }

    @Override
    public SimpleResponse delete(Long id) {
        findById(id);
        chequeRepo.deleteById(id);
        return SimpleResponse.builder()
                .httpStatus(HttpStatus.OK)
                .message(String.format("Cheque with id: %d is successfully deleted", id))
                .build();
    }

    @Override
    public DailyWaiterTotalResponse getDailyTotalByWaiter(Long waiterId, LocalDate date) {
        User waiter = userRepo.findById(waiterId)
                .orElseThrow(() -> new NotFoundException("User not found with id: " + waiterId));
        BigDecimal total = chequeRepo.sumByWaiterAndDate(waiterId, date);
        if (total == null) total = BigDecimal.ZERO;
        return new DailyWaiterTotalResponse(
                waiter.getFirstName() + " " + waiter.getLastName(), date, total);
    }

    @Override
    public DailyRestaurantAverageResponse getDailyAverageByRestaurant(Long restaurantId, LocalDate date) {
        Restaurant restaurant = restaurantRepo.findById(restaurantId)
                .orElseThrow(() -> new NotFoundException("Restaurant not found with id: " + restaurantId));
        BigDecimal avg = chequeRepo.avgByRestaurantAndDate(restaurantId, date);
        if (avg == null) avg = BigDecimal.ZERO;
        return new DailyRestaurantAverageResponse(
                restaurantId, restaurant.getName(), date, avg.setScale(2, RoundingMode.HALF_UP));
    }

    private Cheque findById(Long id) {
        return chequeRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("Cheque not found with id: " + id));
    }

    private ChequeResponse toResponse(Cheque c) {
        double servicePercent = c.getRestaurant().getServicePercent();
        BigDecimal serviceFee = c.getPriceAverage()
                .multiply(BigDecimal.valueOf(servicePercent / 100)).setScale(2, RoundingMode.HALF_UP);
        List<MenuItemResponse> items = c.getMenuItems().stream()
                .map(m -> new MenuItemResponse(
                        m.getId(), m.getName(), m.getImage(), m.getPrice(), m.getDescription(), m.getIsVegetarian(),
                        m.getSubcategory().getId(), m.getSubcategory().getName(),
                        m.getSubcategory().getCategory().getId(), m.getSubcategory().getCategory().getName(),
                        m.getRestaurant().getId(), m.getRestaurant().getName()
                )).collect(Collectors.toList());
        return new ChequeResponse(
                c.getId(),
                c.getWaiter().getFirstName() + " " + c.getWaiter().getLastName(),
                items,
                c.getPriceAverage(),
                servicePercent,
                c.getPriceAverage().add(serviceFee),
                c.getCreatedAt()
        );
    }
}
