package com.tcs.vehicle_managment;

import java.math.BigDecimal;

public class RentalTrip {

    private final VehicleType vehicleType;
    private final BigDecimal distanceKm;
    private final BigDecimal energyUsed;
    private final boolean motorwayUsed;
    private final int tunnelPassages;
    private final BigDecimal cityKm;

    private RentalTrip(Builder b) {
        this.vehicleType = b.vehicleType;
        this.distanceKm = b.distanceKm;
        this.energyUsed = b.energyUsed;
        this.motorwayUsed = b.motorwayUsed;
        this.tunnelPassages = b.tunnelPassages;
        this.cityKm = b.cityKm;
    }

    public static Builder builder() {
        return new Builder();
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public BigDecimal getDistanceKm() {
        return distanceKm;
    }

    public BigDecimal getEnergyUsed() {
        return energyUsed;
    }

    public boolean isMotorwayUsed() {
        return motorwayUsed;
    }

    public int getTunnelPassages() {
        return tunnelPassages;
    }

    public BigDecimal getCityKm() {
        return cityKm;
    }

    public static final class Builder {
        private VehicleType vehicleType;
        private BigDecimal distanceKm = BigDecimal.ZERO;
        private BigDecimal energyUsed = BigDecimal.ZERO;
        private boolean motorwayUsed;
        private int tunnelPassages;
        private BigDecimal cityKm = BigDecimal.ZERO;

        public Builder vehicleType(VehicleType type) {
            this.vehicleType = type;
            return this;
        }

        public Builder distanceKm(double km) {
            this.distanceKm = BigDecimal.valueOf(km);
            return this;
        }

        public Builder energyUsed(double energy) {
            this.energyUsed = BigDecimal.valueOf(energy);
            return this;
        }

        public Builder motorwayUsed(boolean used) {
            this.motorwayUsed = used;
            return this;
        }

        public Builder tunnelPassages(int passages) {
            this.tunnelPassages = passages;
            return this;
        }

        public Builder cityKm(double cityKm) {
            this.cityKm = BigDecimal.valueOf(cityKm);
            return this;
        }

        public RentalTrip build() {
            return new RentalTrip(this);
        }
    }
}