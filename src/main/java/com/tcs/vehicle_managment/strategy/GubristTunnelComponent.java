package com.tcs.vehicle_managment.strategy;

import java.math.BigDecimal;

import com.tcs.vehicle_managment.CostComponent;
import com.tcs.vehicle_managment.RentalTrip;

public class GubristTunnelComponent implements CostComponent {

    public String code() {
        return "TUNNEL";
    }

    public BigDecimal amount(RentalTrip trip) {
        int paid = Math.min(trip.getTunnelPassages(), 2);
        return TUNNEL_FEE.multiply(new BigDecimal(paid)).setScale(SCALE, RM);
    }
}