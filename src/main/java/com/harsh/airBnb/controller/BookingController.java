package com.harsh.airBnb.controller;

import com.harsh.airBnb.dto.BookingDto;
import com.harsh.airBnb.dto.BookingRequest;
import com.harsh.airBnb.dto.GuestDto;
import com.harsh.airBnb.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/booking")
public class BookingController {

    private final BookingService bookingService;

    @PostMapping("/init")
    public ResponseEntity<BookingDto> BookHotel(@RequestBody BookingRequest bookingRequest){
        return ResponseEntity.ok(bookingService.bookHotel(bookingRequest));
    }

    @PostMapping("/{bookingid}/addGuests")
    public ResponseEntity<BookingDto> addGuests(@PathVariable Long bookingid, @RequestBody List<GuestDto> guestDto){
        return ResponseEntity.ok(bookingService.addGuests(bookingid,guestDto));
    }

    @PostMapping("/{bookingid}/payments")
    public ResponseEntity<Map <String, String>> Booking(@PathVariable Long bookingid){
        String SessionUrl=bookingService.initiatePayment(bookingid);
        return ResponseEntity.ok(Map.of("sessionUrl",SessionUrl));
    }

    @PostMapping("/{bookingId}/cancel")
    public ResponseEntity<Void> cancelBooking(@PathVariable Long bookingId) {
        bookingService.cancelBooking(bookingId);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{bookingId}/status")
    public ResponseEntity<Map<String, String>> getBookingStatus(@PathVariable Long bookingId) {
        return ResponseEntity.ok(Map.of("status", bookingService.getBookingStatus(bookingId)));
    }

}
