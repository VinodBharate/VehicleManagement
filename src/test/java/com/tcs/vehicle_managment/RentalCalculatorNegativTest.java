package com.tcs.vehicle_managment;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class RentalCalculatorNegativTest {

    @Test
    @DisplayName("distanceKm == 0 should throw (distance must be > 0)")
    void zeroDistance_throws() {
        RentalTrip trip = RentalTrip.builder()
                .vehicleType(VehicleType.COMPACT_VAN)
                .distanceKm(0) // invalid
                .energyUsed(1)
                .build();

        RentalCalculator calc = new RentalCalculator();
        assertThrows(IllegalArgumentException.class, () -> calc.calculateBreakdown(trip));
    }

    @Test
    @DisplayName("distanceKm < 0 should throw")
    void negativeDistance_throws() {
        RentalTrip trip = RentalTrip.builder()
                .vehicleType(VehicleType.LARGE_VAN)
                .distanceKm(-10) // invalid
                .energyUsed(5)
                .build();

        RentalCalculator calc = new RentalCalculator();
        assertThrows(IllegalArgumentException.class, () -> calc.calculateBreakdown(trip));
    }

    @Test
    @DisplayName("energyUsed < 0 should throw")
    void negativeEnergy_throws() {
        RentalTrip trip = RentalTrip.builder()
                .vehicleType(VehicleType.E_VAN)
                .distanceKm(50)
                .energyUsed(-1) // invalid
                .build();

        RentalCalculator calc = new RentalCalculator();
        assertThrows(IllegalArgumentException.class, () -> calc.calculateBreakdown(trip));
    }

    @Test
    @DisplayName("cityKm < 0 should throw")
    void negativeCityKm_throws() {
        RentalTrip trip = RentalTrip.builder()
                .vehicleType(VehicleType.COMPACT_VAN)
                .distanceKm(10)
                .energyUsed(1)
                .cityKm(-5) // invalid
                .build();

        RentalCalculator calc = new RentalCalculator();
        assertThrows(IllegalArgumentException.class, () -> calc.calculateBreakdown(trip));
    }
}