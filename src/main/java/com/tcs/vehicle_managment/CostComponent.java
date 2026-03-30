package com.tcs.vehicle_managment;

import java.math.BigDecimal;

public interface CostComponent extends CostRule {

    /** Unique code like "BASE", "ENERGY", "MOTORWAY", etc. */
    String code();

    /** Whether this rule applies for the given trip. */
    default boolean appliesTo(RentalTrip trip) {
        return true;
    }

    /** Returns the final amount (>= 0 for fees, negative for bonuses), already scaled. */
    BigDecimal amount(RentalTrip trip);
}