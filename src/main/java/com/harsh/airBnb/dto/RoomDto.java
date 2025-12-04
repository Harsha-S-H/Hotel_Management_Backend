package com.harsh.airBnb.dto;

import com.harsh.airBnb.entity.Hotels;

import lombok.Data;

import java.math.BigDecimal;


@Data
public class RoomDto {

    private Long id;
    private String type;
    private BigDecimal baseprice;
    private String[] photos;
    private String[] ameneties;
    private Integer capacity;
    private Integer totalCount;

}
