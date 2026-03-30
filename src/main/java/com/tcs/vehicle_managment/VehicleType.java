package com.tcs.vehicle_managment;

import java.math.BigDecimal;

public enum VehicleType {

    COMPACT_VAN(new BigDecimal("0.82")),
    LARGE_VAN(new BigDecimal("1.05")),
    E_VAN(new BigDecimal("0.68"));

    private final BigDecimal costPerKm;

    VehicleType(BigDecimal costPerKm) {
        this.costPerKm = costPerKm;
    }

    public BigDecimal getCostPerKm() {
        return costPerKm;
    }
}