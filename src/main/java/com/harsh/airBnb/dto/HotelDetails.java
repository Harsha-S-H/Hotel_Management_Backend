package com.harsh.airBnb.dto;

import com.harsh.airBnb.entity.Room;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class HotelDetails {

    private HotelDto hotel;

    private List<RoomDto> rooms;


}
