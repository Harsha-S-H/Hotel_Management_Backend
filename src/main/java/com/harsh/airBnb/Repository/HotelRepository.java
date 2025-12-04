package com.harsh.airBnb.Repository;

import com.harsh.airBnb.entity.Hotels;
import com.harsh.airBnb.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HotelRepository extends JpaRepository<Hotels, Long> {
    List<Hotels> findByOwner(User user);
}
