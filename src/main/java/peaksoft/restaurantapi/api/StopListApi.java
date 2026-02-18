package peaksoft.restaurantapi.api;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import peaksoft.restaurantapi.dto.SimpleResponse;
import peaksoft.restaurantapi.dto.stoplist.StopListRequest;
import peaksoft.restaurantapi.dto.stoplist.StopListResponse;
import peaksoft.restaurantapi.service.StopListSer;

import java.util.List;

@RestController
@RequestMapping("/api/stop-list")
@RequiredArgsConstructor
public class StopListApi {

    private final StopListSer stopListSer;

    @PostMapping
    public SimpleResponse create(@Valid @RequestBody StopListRequest request) {
        return stopListSer.create(request);
    }

    @GetMapping
    public List<StopListResponse> getAll() {
        return stopListSer.getAll();
    }

    @GetMapping("/{id}")
    public StopListResponse getById(@PathVariable Long id) {
        return stopListSer.getById(id);
    }

    @PutMapping("/{id}")
    public SimpleResponse update(@PathVariable Long id, @Valid @RequestBody StopListRequest request) {
        return stopListSer.update(id, request);
    }

    @DeleteMapping("/{id}")
    public SimpleResponse delete(@PathVariable Long id) {
        return stopListSer.delete(id);
    }
}
