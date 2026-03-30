package com.tcs.vehicle_managment.strategy;

import java.math.BigDecimal;

import com.tcs.vehicle_managment.CostComponent;
import com.tcs.vehicle_managment.RentalTrip;
import com.tcs.vehicle_managment.VehicleType;

public class EnergyComponent implements CostComponent {

    public String code() {
        return "ENERGY";
    }

    public BigDecimal amount(RentalTrip trip) {
        var e = trip.getEnergyUsed();
        if (e.signum() < 0)
            throw new IllegalArgumentException("energyUsed must be >= 0");

        var price = (trip.getVehicleType() == VehicleType.E_VAN)
                ? ELECTRIC_PRICE
                : FUEL_PRICE;

        return e.multiply(price).setScale(SCALE, RM);
    }
}