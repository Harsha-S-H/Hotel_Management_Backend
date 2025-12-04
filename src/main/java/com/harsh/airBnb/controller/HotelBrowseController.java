package com.harsh.airBnb.controller;

import com.harsh.airBnb.dto.HotelDetails;
import com.harsh.airBnb.dto.HotelDto;
import com.harsh.airBnb.dto.HotelMinPriceDto;
import com.harsh.airBnb.dto.HotelSearchRequest;
import com.harsh.airBnb.service.HotelServiceInterface;
import com.harsh.airBnb.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/hotels")
@RequiredArgsConstructor

public class HotelBrowseController {


   private final InventoryService inventoryService;
   private final HotelServiceInterface hotelService;

    @GetMapping("/search")
    public ResponseEntity<Page<HotelMinPriceDto>> searchHotels(@RequestBody HotelSearchRequest hotelSearchRequest){
        Page<HotelMinPriceDto> page=inventoryService.searchHotels(hotelSearchRequest);
        return ResponseEntity.ok(page);
    }

    @GetMapping("/{hotelid}/info")
    public ResponseEntity<HotelDetails>getHotelDetails(@PathVariable Long hotelid){
        HotelDetails hotels= hotelService.getHotelDetails(hotelid);
        return ResponseEntity.ok(hotels);
    }
}
