package com.tcs.vehicle_managment;

import java.math.BigDecimal;

public class ReceiptPrinter {

    public static void printReceipt(RentalTrip trip, CostBreakdown b) {
        System.out.println("\nVehicle: " + trip.getVehicleType());
        System.out.println("Distance Cost: CHF " + b.baseCost);
        System.out.println("Energy Cost: CHF " + b.energyCost);

        if (b.motorwayCost.compareTo(BigDecimal.ZERO) > 0) {
            System.out.println("Motorway Vignette: CHF " + b.motorwayCost);
        }

        if (b.tunnelCost.compareTo(BigDecimal.ZERO) > 0) {
            System.out.println("Tunnel Cost: CHF " + b.tunnelCost);
        }

        if (b.cityCost.compareTo(BigDecimal.ZERO) > 0) {
            System.out.println("City Fee: CHF " + b.cityCost);
        }

        if (b.ecoBonus.compareTo(BigDecimal.ZERO) < 0) {
            System.out.println("Eco Bonus: CHF " + b.ecoBonus);
        }

        System.out.println("Subtotal: CHF " + b.subtotal);
    }
}