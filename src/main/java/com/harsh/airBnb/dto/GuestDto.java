package com.harsh.airBnb.dto;

import com.harsh.airBnb.entity.User;
import com.harsh.airBnb.entity.enums.Gender;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Data
public class GuestDto {

    private Long id;

    private String name;

    private Gender gender;

    private LocalDate dateOfBirth;
}
