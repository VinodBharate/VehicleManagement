package com.tcs.vehicle_managment.strategy;

import java.math.BigDecimal;

import com.tcs.vehicle_managment.CostComponent;
import com.tcs.vehicle_managment.RentalTrip;
import com.tcs.vehicle_managment.VehicleType;

public class EcoBonusComponent implements CostComponent {

    public String code() {
        return "ECO_BONUS";
    }

    public boolean appliesTo(RentalTrip trip) {
        return trip.getVehicleType() == VehicleType.E_VAN;
    }

    public BigDecimal amount(RentalTrip trip) {
        var km = trip.getDistanceKm();
        if (km.signum() <= 0)
            throw new IllegalArgumentException("distanceKm must be > 0");

        if (km.compareTo(ECO_MIN_DISTANCE_KM) <= 0)
            return BigDecimal.ZERO.setScale(SCALE, RM);

        var kwhPer100 = trip.getEnergyUsed()
                .multiply(new BigDecimal("100"))
                .divide(km, 6, RM);

        boolean qualifies = kwhPer100.compareTo(ECO_MAX_KWH_PER_100KM_EXCLUSIVE) < 0;

        return qualifies
                ? ECO_BONUS_AMOUNT.negate().setScale(SCALE, RM)
                : BigDecimal.ZERO.setScale(SCALE, RM);
    }
}