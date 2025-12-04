package com.harsh.airBnb.strategy;


import com.harsh.airBnb.entity.Inventory;

import java.math.BigDecimal;
public interface PricingStrategy {

    BigDecimal calculatePrice(Inventory inventory);
}
