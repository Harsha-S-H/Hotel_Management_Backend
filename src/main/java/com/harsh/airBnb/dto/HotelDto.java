package com.harsh.airBnb.dto;

import com.harsh.airBnb.entity.HotelContactInfo;

import lombok.Builder;
import lombok.Data;


@Data
public class HotelDto {

    private Long id;

    private String name;

    private String city;

    private String[] photos;

    private String[] ameneties;

    private HotelContactInfo contactInfo;

    private Boolean active;




}
