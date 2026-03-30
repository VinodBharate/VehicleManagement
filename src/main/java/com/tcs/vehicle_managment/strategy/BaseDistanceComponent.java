package com.tcs.vehicle_managment.strategy;

import java.math.BigDecimal;

import com.tcs.vehicle_managment.CostComponent;
import com.tcs.vehicle_managment.RentalTrip;

public class BaseDistanceComponent implements CostComponent {

    public String code() {
        return "BASE";
    }

    @Override
    public BigDecimal amount(RentalTrip trip) {
        var km = trip.getDistanceKm();
        if (km.signum() <= 0)
            throw new IllegalArgumentException("distanceKm must be > 0");

        return km.multiply(trip.getVehicleType().getCostPerKm())
                 .setScale(SCALE, RM);
    }
}