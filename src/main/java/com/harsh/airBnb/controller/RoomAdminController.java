package com.harsh.airBnb.controller;

import com.harsh.airBnb.dto.RoomDto;
import com.harsh.airBnb.service.RoomServiceImpl;
import com.harsh.airBnb.service.RoomServiceInterface;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/hotels/{hotelid}/rooms")
@RequiredArgsConstructor

public class RoomAdminController {

    private final RoomServiceInterface roomService;

    @PostMapping
    public ResponseEntity<RoomDto> createRoom(@PathVariable Long hotelid, @RequestBody RoomDto roomDto){
        RoomDto room= roomService.createRoom(hotelid, roomDto);
        return new ResponseEntity<>(room, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<RoomDto>> getAllRooms(@PathVariable Long hotelid){
        List<RoomDto> room =roomService.getAllRoomsInHotel(hotelid);
        return ResponseEntity.ok(room);
    }

    @GetMapping("/{roomid}")
    public ResponseEntity<RoomDto> getRoomsById(@PathVariable Long roomid){
        RoomDto roomDto=roomService.getRoomById(roomid);
        return ResponseEntity.ok(roomDto);
    }

    @DeleteMapping("/{roomid}")
    public ResponseEntity<Void> deleteRoomById(@PathVariable Long roomid){
        roomService.deleteRoomById(roomid);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{roomId}")

    public ResponseEntity<RoomDto> updateRoomById(@PathVariable Long hotelId, @PathVariable Long roomId,
                                                  @RequestBody RoomDto roomDto) {
        return ResponseEntity.ok(roomService.updateRoomById(hotelId, roomId, roomDto));
    }

}
