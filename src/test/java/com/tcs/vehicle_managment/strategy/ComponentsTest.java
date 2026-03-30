package com.tcs.vehicle_managment.strategy;

import com.tcs.vehicle_managment.RentalTrip;
import com.tcs.vehicle_managment.VehicleType;
import com.tcs.vehicle_managment.strategy.BaseDistanceComponent;
import com.tcs.vehicle_managment.strategy.CityCongestionComponent;
import com.tcs.vehicle_managment.strategy.EcoBonusComponent;
import com.tcs.vehicle_managment.strategy.EnergyComponent;
import com.tcs.vehicle_managment.strategy.GubristTunnelComponent;
import com.tcs.vehicle_managment.strategy.MotorwayVignetteComponent;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.DisplayName;

public class ComponentsTest {

    private final BaseDistanceComponent comp = new BaseDistanceComponent();
    private final EnergyComponent energyComp = new EnergyComponent();
    private final MotorwayVignetteComponent motorwayComp = new MotorwayVignetteComponent();
    private final GubristTunnelComponent tunnelComp = new GubristTunnelComponent();
    private final CityCongestionComponent cityKmComp = new CityCongestionComponent();
    private final EcoBonusComponent ecoComp = new EcoBonusComponent();

    @Test
    @DisplayName("BaseDistanceComponent unit test1")
    void calculates_base_cost_for_compact() {
        RentalTrip t = RentalTrip.builder()
                .vehicleType(VehicleType.COMPACT_VAN)
                .distanceKm(40)
                .energyUsed(5)
                .build();

        BigDecimal amount = comp.amount(t);
        assertEquals(new BigDecimal("32.80"), amount); // 40 * 0.82
    }

    @Test
    @DisplayName("BaseDistanceComponent unit test2")
    void throws_when_distance_is_zero_or_negative() {
        RentalTrip zero = RentalTrip.builder()
                .vehicleType(VehicleType.E_VAN)
                .distanceKm(0)
                .energyUsed(5)
                .build();

        RentalTrip neg = RentalTrip.builder()
                .vehicleType(VehicleType.E_VAN)
                .distanceKm(-1)
                .energyUsed(5)
                .build();

        assertThrows(IllegalArgumentException.class, () -> comp.amount(zero));
        assertThrows(IllegalArgumentException.class, () -> comp.amount(neg));
    }

    @Test
    @DisplayName("EnergyDistanceComponent unit test1")
    void uses_fuel_price_for_compact_and_large_vans() {
        // Compact: 5 liters * 1.95
        RentalTrip compact = RentalTrip.builder()
                .vehicleType(VehicleType.COMPACT_VAN)
                .distanceKm(40)
                .energyUsed(5)
                .build();

        assertEquals(new BigDecimal("9.75"), energyComp.amount(compact));

        // Large: 15 liters * 1.95
        RentalTrip large = RentalTrip.builder()
                .vehicleType(VehicleType.LARGE_VAN)
                .distanceKm(180)
                .energyUsed(15)
                .build();

        assertEquals(new BigDecimal("29.25"), energyComp.amount(large));
    }

    @Test
    @DisplayName("EnergyDistanceComponent unit test2")
    void uses_electric_price_for_evan() {
        // E-Van: 20 kWh * 0.30
        RentalTrip evan = RentalTrip.builder()
                .vehicleType(VehicleType.E_VAN)
                .distanceKm(95)
                .energyUsed(20)
                .build();

        assertEquals(new BigDecimal("6.00"), energyComp.amount(evan));
    }

    @Test
    @DisplayName("EnergyComponent unit test3")
    void throws_when_energy_is_negative() {
        RentalTrip t = RentalTrip.builder()
                .vehicleType(VehicleType.E_VAN)
                .distanceKm(10)
                .energyUsed(-1)
                .build();

        assertThrows(IllegalArgumentException.class, () -> energyComp.amount(t));
    }

    @Test
    @DisplayName("MotorwayComponent unit test1")
    void applies_only_when_motorway_used() {
        RentalTrip used = RentalTrip.builder()
                .vehicleType(VehicleType.COMPACT_VAN)
                .distanceKm(10)
                .energyUsed(1)
                .motorwayUsed(true)
                .build();

        RentalTrip notUsed = RentalTrip.builder()
                .vehicleType(VehicleType.COMPACT_VAN)
                .distanceKm(10)
                .energyUsed(1)
                .motorwayUsed(false)
                .build();

        assertTrue(motorwayComp.appliesTo(used));
        assertFalse(motorwayComp.appliesTo(notUsed));
    }

    @Test
    @DisplayName("MotorwayComponent unit test2")
    void amount_is_flat_9_chf() {
        RentalTrip used = RentalTrip.builder()
                .vehicleType(VehicleType.COMPACT_VAN)
                .distanceKm(10)
                .energyUsed(1)
                .motorwayUsed(true)
                .build();

        assertEquals(new BigDecimal("9.00"), motorwayComp.amount(used));
    }

    @Test
    @DisplayName("TunnelComponent unit test1")
    void charges_2_50_per_passage_capped_at_two() {
        RentalTrip t0 = RentalTrip.builder()
                .vehicleType(VehicleType.COMPACT_VAN)
                .distanceKm(10)
                .energyUsed(1)
                .tunnelPassages(0)
                .build();

        RentalTrip t1 = RentalTrip.builder()
                .vehicleType(VehicleType.COMPACT_VAN)
                .distanceKm(10)
                .energyUsed(1)
                .tunnelPassages(1)
                .build();

        RentalTrip t2 = RentalTrip.builder()
                .vehicleType(VehicleType.COMPACT_VAN)
                .distanceKm(10)
                .energyUsed(1)
                .tunnelPassages(2)
                .build();

        RentalTrip t5 = RentalTrip.builder()
                .vehicleType(VehicleType.COMPACT_VAN)
                .distanceKm(10)
                .energyUsed(1)
                .tunnelPassages(5)
                .build();

        assertEquals(new BigDecimal("0.00"), tunnelComp.amount(t0));
        assertEquals(new BigDecimal("2.50"), tunnelComp.amount(t1));
        assertEquals(new BigDecimal("5.00"), tunnelComp.amount(t2));
        assertEquals(new BigDecimal("5.00"), tunnelComp.amount(t5));
    }

    @Test
    @DisplayName("CityComponent unit test1")
    void charges_1_chf_per_city_km() {
        RentalTrip t = RentalTrip.builder()
                .vehicleType(VehicleType.LARGE_VAN)
                .distanceKm(180)
                .energyUsed(15)
                .cityKm(30)
                .build();

        assertEquals(new BigDecimal("30.00"), cityKmComp.amount(t));
    }

    @Test
    @DisplayName("CityComponent unit test2")
    void throws_when_city_km_negative() {
        RentalTrip t = RentalTrip.builder()
                .vehicleType(VehicleType.LARGE_VAN)
                .distanceKm(10)
                .energyUsed(1)
                .cityKm(-1)
                .build();

        assertThrows(IllegalArgumentException.class, () -> cityKmComp.amount(t));
    }

    @Test
    @DisplayName("EcoBonusComponent unit test1")
    void applies_only_to_evan() {
        RentalTrip ev = RentalTrip.builder()
                .vehicleType(VehicleType.E_VAN)
                .distanceKm(90)
                .energyUsed(18)
                .build();

        RentalTrip cv = RentalTrip.builder()
                .vehicleType(VehicleType.COMPACT_VAN)
                .distanceKm(90)
                .energyUsed(5)
                .build();

        assertTrue(ecoComp.appliesTo(ev));
        assertFalse(ecoComp.appliesTo(cv));
    }

    @Test
    @DisplayName("EcoBonusComponent unit test2")
    void throws_if_distance_zero_or_negative() {
        RentalTrip zero = RentalTrip.builder()
                .vehicleType(VehicleType.E_VAN)
                .distanceKm(0)
                .energyUsed(10)
                .build();

        RentalTrip neg = RentalTrip.builder()
                .vehicleType(VehicleType.E_VAN)
                .distanceKm(-1)
                .energyUsed(10)
                .build();

        assertThrows(IllegalArgumentException.class, () -> ecoComp.amount(zero));
        assertThrows(IllegalArgumentException.class, () -> ecoComp.amount(neg));
    }
}