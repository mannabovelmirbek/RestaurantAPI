package peaksoft.restaurantapi.service;

import peaksoft.restaurantapi.dto.SimpleResponse;
import peaksoft.restaurantapi.dto.stoplist.StopListRequest;
import peaksoft.restaurantapi.dto.stoplist.StopListResponse;

import java.util.List;

public interface StopListSer {
    SimpleResponse create(StopListRequest request);
    StopListResponse getById(Long id);
    List<StopListResponse> getAll();
    SimpleResponse update(Long id, StopListRequest request);
    SimpleResponse delete(Long id);
}
