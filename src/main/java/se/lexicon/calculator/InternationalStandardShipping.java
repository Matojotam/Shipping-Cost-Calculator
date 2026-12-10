
package se.lexicon.calculator;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import se.lexicon.model.Destination;
import se.lexicon.model.ShippingRequest;
import se.lexicon.model.Speed;
import se.lexicon.service.ShippingCostCalculator;

@Component
public class InternationalStandardShipping implements ShippingCostCalculator {

    private final double baseCost;
    private final double costPerKg;

    public InternationalStandardShipping(
            @Value("${shipping.international.standard.base-cost}") double baseCost,
            @Value("${shipping.international.standard.cost-per-kg}") double costPerKg) {
        this.baseCost = baseCost;
        this.costPerKg = costPerKg;
    }

    @PostConstruct
    public void init() {
        System.out.println("International Standard Shipping bean initialized");
    }

    public boolean supports(ShippingRequest r) {
        return r.destination() == Destination.INTERNATIONAL
                && r.speed() == Speed.STANDARD;
    }

    public double calculate(ShippingRequest r) {
        return baseCost + costPerKg * r.weightKg();
    }
}
