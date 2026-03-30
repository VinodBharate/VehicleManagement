package com.tcs.vehicle_managment;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.tcs.vehicle_managment.strategy.BaseDistanceComponent;
import com.tcs.vehicle_managment.strategy.CityCongestionComponent;
import com.tcs.vehicle_managment.strategy.EcoBonusComponent;
import com.tcs.vehicle_managment.strategy.EnergyComponent;
import com.tcs.vehicle_managment.strategy.GubristTunnelComponent;
import com.tcs.vehicle_managment.strategy.MotorwayVignetteComponent;

public class RentalCalculator implements CostRule {

    private final List<CostComponent> components;

    public RentalCalculator() {
        this(List.of(
                new BaseDistanceComponent(),
                new EnergyComponent(),
                new MotorwayVignetteComponent(),
                new GubristTunnelComponent(),
                new CityCongestionComponent(),
                new EcoBonusComponent()
        ));
    }

    public RentalCalculator(List<CostComponent> components) {
        this.components = List.copyOf(components);
    }

    private Map<String, BigDecimal> computeAll(RentalTrip trip) {
        return components.stream()
                .filter(c -> c.appliesTo(trip))
                .collect(Collectors.toMap(CostComponent::code, c -> c.amount(trip)));
    }

    public CostBreakdown calculateBreakdown(RentalTrip trip) {

        Map<String, BigDecimal> map1 = computeAll(trip);

        BigDecimal base = map1.getOrDefault("BASE", DefaultVal());
        BigDecimal energy = map1.getOrDefault("ENERGY", DefaultVal());
        BigDecimal motorway = map1.getOrDefault("MOTORWAY", DefaultVal());
        BigDecimal tunnel = map1.getOrDefault("TUNNEL", DefaultVal());
        BigDecimal city = map1.getOrDefault("CITY", DefaultVal());
        BigDecimal ecoBonus = map1.getOrDefault("ECO_BONUS", DefaultVal());

        BigDecimal subtotal = map1.values()
                .stream()
                .reduce(DefaultVal(), BigDecimal::add)
                .setScale(SCALE, RM);

        return CostBreakdown.builder()
                .baseCost(base)
                .energyCost(energy)
                .motorwayCost(motorway)
                .tunnelCost(tunnel)
                .cityCost(city)
                .ecoBonus(ecoBonus)
                .subtotal(subtotal)
                .build();
    }

    public BigDecimal calculateTotalCost(RentalTrip trip) {
        return calculateBreakdown(trip).subtotal;
    }

    private BigDecimal DefaultVal() {
        return BigDecimal.ZERO.setScale(SCALE, RM);
    }
}