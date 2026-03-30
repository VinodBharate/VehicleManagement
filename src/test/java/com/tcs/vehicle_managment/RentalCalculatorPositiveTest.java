package com.tcs.vehicle_managment;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class RentalCalculatorPositiveTest {

    @Test
    @DisplayName("E-Van: 95 km, 20 kWh, motorway used, Gubrist x3 → breakdown & subtotal match")
    void eVanSampleTrip_receiptMatches() {
        RentalTrip trip = RentalTrip.builder()
                .vehicleType(VehicleType.E_VAN)
                .distanceKm(95)
                .energyUsed(20)
                .motorwayUsed(true)
                .tunnelPassages(3)
                .cityKm(0)
                .build();

        RentalCalculator calc = new RentalCalculator();
        CostBreakdown b = calc.calculateBreakdown(trip);

        assertEquals(new BigDecimal("64.60"), b.baseCost);
        assertEquals(new BigDecimal("6.00"), b.energyCost);
        assertEquals(new BigDecimal("9.00"), b.motorwayCost);
        assertEquals(new BigDecimal("5.00"), b.tunnelCost);
        assertEquals(new BigDecimal("0.00"), b.cityCost);
        assertEquals(new BigDecimal("-10.00"), b.ecoBonus);
        assertEquals(new BigDecimal("74.60"), b.subtotal);
    }

    @Test
    @DisplayName("Compact Van: 40 km, 5 liters → breakdown & subtotal match")
    void compactVanSampleTrip_receiptMatches() {
        RentalTrip trip = RentalTrip.builder()
                .vehicleType(VehicleType.COMPACT_VAN)
                .distanceKm(40)
                .energyUsed(5)
                .motorwayUsed(false)
                .tunnelPassages(0)
                .cityKm(0)
                .build();

        RentalCalculator calc = new RentalCalculator();
        CostBreakdown b = calc.calculateBreakdown(trip);

        assertEquals(new BigDecimal("32.80"), b.baseCost);
        assertEquals(new BigDecimal("9.75"), b.energyCost);
        assertEquals(new BigDecimal("0.00"), b.motorwayCost);
        assertEquals(new BigDecimal("0.00"), b.tunnelCost);
        assertEquals(new BigDecimal("0.00"), b.cityCost);
        assertEquals(new BigDecimal("0.00"), b.ecoBonus);
        assertEquals(new BigDecimal("42.55"), b.subtotal);
    }

    @Test
    @DisplayName("Large Van: 180 km, 15 liters, 30 km city → breakdown & subtotal match")
    void largeVanSampleTrip_receiptMatches() {
        RentalTrip trip = RentalTrip.builder()
                .vehicleType(VehicleType.LARGE_VAN)
                .distanceKm(180)
                .energyUsed(15)
                .motorwayUsed(false)
                .tunnelPassages(0)
                .cityKm(30)
                .build();

        RentalCalculator calc = new RentalCalculator();
        CostBreakdown b = calc.calculateBreakdown(trip);

        assertEquals(new BigDecimal("189.00"), b.baseCost);
        assertEquals(new BigDecimal("29.25"), b.energyCost);
        assertEquals(new BigDecimal("0.00"), b.motorwayCost);
        assertEquals(new BigDecimal("0.00"), b.tunnelCost);
        assertEquals(new BigDecimal("30.00"), b.cityCost);
        assertEquals(new BigDecimal("0.00"), b.ecoBonus);
        assertEquals(new BigDecimal("248.25"), b.subtotal);
    }

    @Test
    @DisplayName("Grand total across all three example trips is CHF 365.40")
    void grandTotal_matchesExpected() {
        RentalTrip t1 = RentalTrip.builder()
                .vehicleType(VehicleType.E_VAN)
                .distanceKm(95)
                .energyUsed(20)
                .motorwayUsed(true)
                .tunnelPassages(3)
                .cityKm(0)
                .build();

        RentalTrip t2 = RentalTrip.builder()
                .vehicleType(VehicleType.COMPACT_VAN)
                .distanceKm(40)
                .energyUsed(5)
                .motorwayUsed(false)
                .tunnelPassages(0)
                .cityKm(0)
                .build();

        RentalTrip t3 = RentalTrip.builder()
                .vehicleType(VehicleType.LARGE_VAN)
                .distanceKm(180)
                .energyUsed(15)
                .motorwayUsed(false)
                .tunnelPassages(0)
                .cityKm(30)
                .build();

        RentalCalculator calc = new RentalCalculator();

        BigDecimal total = BigDecimal.ZERO.setScale(CostRule.SCALE, CostRule.RM);
        total = total.add(calc.calculateBreakdown(t1).subtotal);
        total = total.add(calc.calculateBreakdown(t2).subtotal);
        total = total.add(calc.calculateBreakdown(t3).subtotal);

        assertEquals(new BigDecimal("365.40"), total);
    }

    @Test
    @DisplayName("Gubrist tunnel fee capped at two paid passages per day")
    void tunnelFee_cappedAtTwo() {
        RentalTrip t0 = RentalTrip.builder()
                .vehicleType(VehicleType.COMPACT_VAN)
                .distanceKm(10)
                .energyUsed(1)
                .motorwayUsed(false)
                .tunnelPassages(0)
                .cityKm(0)
                .build();

        RentalTrip t1 = RentalTrip.builder()
                .vehicleType(VehicleType.COMPACT_VAN)
                .distanceKm(10)
                .energyUsed(1)
                .motorwayUsed(false)
                .tunnelPassages(1)
                .cityKm(0)
                .build();

        RentalTrip t2 = RentalTrip.builder()
                .vehicleType(VehicleType.COMPACT_VAN)
                .distanceKm(10)
                .energyUsed(1)
                .motorwayUsed(false)
                .tunnelPassages(2)
                .cityKm(0)
                .build();

        RentalTrip t5 = RentalTrip.builder()
                .vehicleType(VehicleType.COMPACT_VAN)
                .distanceKm(10)
                .energyUsed(1)
                .motorwayUsed(false)
                .tunnelPassages(5)
                .cityKm(0)
                .build();

        RentalCalculator calc = new RentalCalculator();

        assertEquals(new BigDecimal("0.00"), calc.calculateBreakdown(t0).tunnelCost);
        assertEquals(new BigDecimal("2.50"), calc.calculateBreakdown(t1).tunnelCost);
        assertEquals(new BigDecimal("5.00"), calc.calculateBreakdown(t2).tunnelCost);
        assertEquals(new BigDecimal("5.00"), calc.calculateBreakdown(t5).tunnelCost,
                "More than 2 should still cap at 2");
    }

    @Test
    @DisplayName("Eco-bonus applies only when distance > 80 and kWh/100km < 22")
    void ecoBonus_boundaryChecks() {
        // qualifies: 90 km, 18 kWh => 20.00 kWh/100km
        RentalTrip qualifies = RentalTrip.builder()
                .vehicleType(VehicleType.E_VAN)
                .distanceKm(90)
                .energyUsed(18)
                .build();

        // no bonus: exactly 80 km
        RentalTrip exactly80 = RentalTrip.builder()
                .vehicleType(VehicleType.E_VAN)
                .distanceKm(80)
                .energyUsed(16)
                .build();

        // no bonus: exactly 22 kWh/100km
        RentalTrip exactly22 = RentalTrip.builder()
                .vehicleType(VehicleType.E_VAN)
                .distanceKm(100)
                .energyUsed(22)
                .build();

        // no bonus: non-EV
        RentalTrip compact = RentalTrip.builder()
                .vehicleType(VehicleType.COMPACT_VAN)
                .distanceKm(100)
                .energyUsed(5)
                .build();

        RentalCalculator calc = new RentalCalculator();

        assertEquals(new BigDecimal("-10.00"), calc.calculateBreakdown(qualifies).ecoBonus,
                "Qualifies => -10.00");
        assertEquals(new BigDecimal("0.00"), calc.calculateBreakdown(exactly80).ecoBonus,
                "Exactly 80 => no bonus");
        assertEquals(new BigDecimal("0.00"), calc.calculateBreakdown(exactly22).ecoBonus,
                "Exactly 22 => no bonus");
        assertEquals(new BigDecimal("0.00"), calc.calculateBreakdown(compact).ecoBonus,
                "Non EV => no bonus");
    }
}