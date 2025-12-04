package com.harsh.airBnb.Repository;

import com.harsh.airBnb.entity.Guests;
import com.harsh.airBnb.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GuestRepository extends JpaRepository< Guests, Long> {
    List<Guests> findByUser(User user);
}
