package com.tcs.vehicle_managment.strategy;

import java.math.BigDecimal;

import com.tcs.vehicle_managment.CostComponent;
import com.tcs.vehicle_managment.RentalTrip;

public class MotorwayVignetteComponent implements CostComponent {

    public String code() {
        return "MOTORWAY";
    }

    public boolean appliesTo(RentalTrip trip) {
        return trip.isMotorwayUsed();
    }

    public BigDecimal amount(RentalTrip trip) {
        return MOTORWAY_VIGNETTE.setScale(SCALE, RM);
    }
}