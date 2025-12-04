package com.harsh.airBnb.service;

import com.harsh.airBnb.dto.RoomDto;
import lombok.Builder;
import lombok.Data;
import org.springframework.stereotype.Service;

import java.util.List;


public interface RoomServiceInterface {

     RoomDto createRoom(Long hotelId, RoomDto roomDto);

     List<RoomDto> getAllRoomsInHotel(Long hotelId);

     RoomDto getRoomById(Long roomId);

    void deleteRoomById(Long roomId);

    RoomDto updateRoomById(Long hotelId, Long roomId, RoomDto roomDto);
}
