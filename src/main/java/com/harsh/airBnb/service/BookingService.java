package com.harsh.airBnb.service;

import com.harsh.airBnb.dto.BookingDto;
import com.harsh.airBnb.dto.BookingRequest;
import com.harsh.airBnb.dto.GuestDto;
import com.harsh.airBnb.dto.HotelReportDto;
import com.stripe.model.Event;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public interface BookingService {
    BookingDto bookHotel(BookingRequest bookingRequest);

    BookingDto addGuests(Long bookingid, List<GuestDto> guestDto);


    String initiatePayment(Long bookingid);

    void capturePayment(Event event);

    void cancelBooking(Long bookingId);

    String getBookingStatus(Long bookingId);

    List<BookingDto> getAllBookingsByHotelId(Long hotelId);

    HotelReportDto getHotelReport(Long hotelId, LocalDate startDate, LocalDate endDate);

    List<BookingDto> getMyBookings();
}
