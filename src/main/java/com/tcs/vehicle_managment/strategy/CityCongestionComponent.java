package com.tcs.vehicle_managment.strategy;

import java.math.BigDecimal;

import com.tcs.vehicle_managment.CostComponent;
import com.tcs.vehicle_managment.RentalTrip;

public class CityCongestionComponent implements CostComponent {

    public String code() {
        return "CITY";
    }

    public BigDecimal amount(RentalTrip trip) {
        var cityKm = trip.getCityKm();
        
        if (cityKm.signum() < 0)
            throw new IllegalArgumentException("cityKm must be >= 0");

        return cityKm.multiply(CITY_FEE).setScale(SCALE, RM);
    }
}