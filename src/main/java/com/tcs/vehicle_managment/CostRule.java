package com.tcs.vehicle_managment;

import java.math.BigDecimal;
import java.math.RoundingMode;

public interface CostRule {

    static final BigDecimal FUEL_PRICE = new BigDecimal("1.95");
    static final BigDecimal ELECTRIC_PRICE = new BigDecimal("0.30");
    static final BigDecimal MOTORWAY_VIGNETTE = new BigDecimal("9.00");
    static final BigDecimal TUNNEL_FEE = new BigDecimal("2.50");
    static final BigDecimal CITY_FEE = new BigDecimal("1.00");

    // Eco-bonus rules
    static final BigDecimal ECO_BONUS_AMOUNT = new BigDecimal("10.00");
    static final BigDecimal ECO_MIN_DISTANCE_KM = new BigDecimal("80");
    static final BigDecimal ECO_MAX_KWH_PER_100KM_EXCLUSIVE = new BigDecimal("22.00");

    static final int SCALE = 2;
    static final RoundingMode RM = RoundingMode.HALF_UP;
}