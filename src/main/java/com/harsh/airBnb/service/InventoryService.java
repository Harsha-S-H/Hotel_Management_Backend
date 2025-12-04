package com.harsh.airBnb.service;

import com.harsh.airBnb.dto.*;
import com.harsh.airBnb.entity.Room;
import org.springframework.data.domain.Page;

import java.util.List;

public interface InventoryService {

    void addYearInventory(Room room);

    void deleteInventoryByRoom(Room room);

    Page<HotelMinPriceDto> searchHotels(HotelSearchRequest hotelSearchRequest);

    List<InventoryDto> getAllInventoryByRoom(Long roomId);

    void updateInventory(Long roomId, UpdateInventoryRequestDto updateInventoryRequestDto);
}
