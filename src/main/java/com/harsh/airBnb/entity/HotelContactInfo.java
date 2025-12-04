package com.harsh.airBnb.entity;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

@Embeddable
@Getter
@Setter
public class HotelContactInfo {
    private String address;
    private String phonenumber;
    private String email;
    private String location;
}
