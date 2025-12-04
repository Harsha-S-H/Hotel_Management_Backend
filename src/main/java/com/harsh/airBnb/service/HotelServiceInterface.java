package com.harsh.airBnb.service;


import com.harsh.airBnb.dto.HotelDetails;
import com.harsh.airBnb.dto.HotelDto;
import com.harsh.airBnb.entity.Hotels;

import java.util.List;

public interface HotelServiceInterface {

     HotelDetails getHotelDetails(Long hotelid) ;

    HotelDto createNewHotels(HotelDto hotelDto);

    HotelDto getHotelById(Long id);

    HotelDto updateHotelById(Long id, HotelDto hoteldto);

    void deleteHotelById(Long id);

    void activateHotel(Long hotelid);

    List<HotelDto> getAllHotels();
}
