package com.tcs.vehicle_managment;

import java.math.BigDecimal;

public class CostBreakdown {

    public final BigDecimal baseCost;
    public final BigDecimal energyCost;
    public final BigDecimal motorwayCost;
    public final BigDecimal tunnelCost;
    public final BigDecimal cityCost;
    public final BigDecimal ecoBonus;
    public final BigDecimal subtotal;

    private CostBreakdown(Builder b) {
        this.baseCost = b.baseCost;
        this.energyCost = b.energyCost;
        this.motorwayCost = b.motorwayCost;
        this.tunnelCost = b.tunnelCost;
        this.cityCost = b.cityCost;
        this.ecoBonus = b.ecoBonus;
        this.subtotal = b.subtotal;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private BigDecimal baseCost = z();
        private BigDecimal energyCost = z();
        private BigDecimal motorwayCost = z();
        private BigDecimal tunnelCost = z();
        private BigDecimal cityCost = z();
        private BigDecimal ecoBonus = z();
        private BigDecimal subtotal = z();

        private static BigDecimal z() {
            return BigDecimal.ZERO.setScale(CostRule.SCALE, CostRule.RM);
        }

        public Builder baseCost(BigDecimal v) {
            this.baseCost = v;
            return this;
        }

        public Builder energyCost(BigDecimal v) {
            this.energyCost = v;
            return this;
        }

        public Builder motorwayCost(BigDecimal v) {
            this.motorwayCost = v;
            return this;
        }

        public Builder tunnelCost(BigDecimal v) {
            this.tunnelCost = v;
            return this;
        }

        public Builder cityCost(BigDecimal v) {
            this.cityCost = v;
            return this;
        }

        public Builder ecoBonus(BigDecimal v) {
            this.ecoBonus = v;
            return this;
        }

        public Builder subtotal(BigDecimal v) {
            this.subtotal = v;
            return this;
        }

        public CostBreakdown build() {
            return new CostBreakdown(this);
        }
    }
}