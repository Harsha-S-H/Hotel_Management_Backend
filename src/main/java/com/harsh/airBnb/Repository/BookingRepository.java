package com.harsh.airBnb.Repository;

import com.harsh.airBnb.entity.Booking;
import com.harsh.airBnb.entity.Hotels;
import com.harsh.airBnb.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public interface BookingRepository extends JpaRepository<Booking,Long> {
    Optional<Booking> findByPaymentSessionId(String sessionId);

    List<Booking> findByHotel(Hotels hotel);

    List<Booking> findByHotelAndCreatedAtBetween(Hotels hotel, LocalDateTime startDateTime, LocalDateTime endDateTime);

  List<Booking> findByUser(User user);
}
