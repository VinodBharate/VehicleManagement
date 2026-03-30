package com.tcs.vehicle_managment;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class App {

    public static void main(String[] args) {
        System.out.println("Jeff's Car Rental Module!");

        RentalTrip trip1 = RentalTrip.builder()
                .vehicleType(VehicleType.E_VAN)
                .distanceKm(95)
                .energyUsed(20)
                .motorwayUsed(true)
                .tunnelPassages(3)
                .cityKm(0)
                .build();

        RentalTrip trip2 = RentalTrip.builder()
                .vehicleType(VehicleType.COMPACT_VAN)
                .distanceKm(40)
                .energyUsed(5)
                .motorwayUsed(false)
                .tunnelPassages(0)
                .cityKm(0)
                .build();

        RentalTrip trip3 = RentalTrip.builder()
                .vehicleType(VehicleType.LARGE_VAN)
                .distanceKm(180)
                .energyUsed(15)
                .motorwayUsed(false)
                .tunnelPassages(0)
                .cityKm(30)
                .build();

        List<RentalTrip> trips = new ArrayList<>();
        trips.add(trip1);
        trips.add(trip2);
        trips.add(trip3);

        RentalCalculator calculator = new RentalCalculator();

        BigDecimal grandTotal = BigDecimal.ZERO.setScale(CostRule.SCALE, CostRule.RM);

        for (RentalTrip trip : trips) {
            CostBreakdown breakdown = calculator.calculateBreakdown(trip);
            ReceiptPrinter.printReceipt(trip, breakdown);
            grandTotal = grandTotal.add(breakdown.subtotal);
        }

        System.out.println("\n==============================");
        System.out.println("Grand Total (Company Earnings)");
        System.out.println("CHF " + grandTotal);
    }
}