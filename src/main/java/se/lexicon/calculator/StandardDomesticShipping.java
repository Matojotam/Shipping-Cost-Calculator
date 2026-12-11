package se.lexicon.calculator;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import se.lexicon.model.Destination;
import se.lexicon.model.ShippingRequest;
import se.lexicon.model.Speed;
import se.lexicon.service.ShippingCostCalculator;

@Component
public class StandardDomesticShipping implements ShippingCostCalculator {
    private final double baseCost;
    private final double costPerKg;

    public StandardDomesticShipping(
            @Value("${shipping.domestic.standard.base-cost}") double baseCost,
            @Value("${shipping.domestic.standard.cost-per-kg}") double costPerKg) {
        this.baseCost = baseCost;
        this.costPerKg = costPerKg;
    }

    @PostConstruct
    public void init() {
        System.out.println("Standard Domestic Shipping bean initialized");
    }

    public boolean supports(ShippingRequest r) {
        return r.destination() == Destination.DOMESTIC && r.speed() == Speed.STANDARD;
    }

    public double calculate(ShippingRequest r) {
        return baseCost + costPerKg * r.weightKg();
    }
}
