package com.harsh.airBnb.service;

import com.harsh.airBnb.entity.Booking;

public interface checkoutService {

     String getCheckoutSession(Booking booking, String successUrl, String failureUrl);
}
