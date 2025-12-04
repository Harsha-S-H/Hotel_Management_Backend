package com.harsh.airBnb.dto;

import com.harsh.airBnb.entity.Hotels;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class HotelMinPriceDto {

    private Hotels hotel;

    private Double price;
}
