
package se.lexicon;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import se.lexicon.calculator.DomesticExpressShipping;
import se.lexicon.calculator.ExpressInternationalShipping;
import se.lexicon.calculator.InternationalStandardShipping;
import se.lexicon.calculator.StandardDomesticShipping;
import se.lexicon.config.AppConfig;
import se.lexicon.model.Destination;
import se.lexicon.model.ShippingRequest;
import se.lexicon.model.Speed;
import se.lexicon.service.ShippingCalculatorFactory;
import se.lexicon.service.ShippingService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class ConstructorInjectionTest {

    private AnnotationConfigApplicationContext context;

    @BeforeEach
    void startContext() {
        context = new AnnotationConfigApplicationContext(AppConfig.class);
    }

    @AfterEach
    void closeContext() {
        context.close();
    }

    @Test
    void factoryUsesCalculatorBeansInjectedBySpring() {
        ShippingCalculatorFactory factory =
                context.getBean(ShippingCalculatorFactory.class);

        assertSame(
                context.getBean(StandardDomesticShipping.class),
                factory.getCalculator(
                        new ShippingRequest(Destination.DOMESTIC, Speed.STANDARD, 10.0)
                )
        );

        assertSame(
                context.getBean(ExpressInternationalShipping.class),
                factory.getCalculator(
                        new ShippingRequest(Destination.INTERNATIONAL, Speed.EXPRESS, 15.0)
                )
        );
    }

    @ParameterizedTest
    @CsvSource({
            "DOMESTIC, STANDARD, 10.0, 17.0",
            "INTERNATIONAL, EXPRESS, 15.0, 92.5",
            "DOMESTIC, STANDARD, 5.0, 11.0",
            "INTERNATIONAL, EXPRESS, 20.0, 115.0"
    })
    void serviceQuotesUsingInjectedDependencies(
            Destination destination,
            Speed speed,
            double weightKg,
            double expectedCost) {

        ShippingService service = context.getBean(ShippingService.class);

        assertEquals(
                expectedCost,
                service.quote(new ShippingRequest(destination, speed, weightKg)),
                0.000001
        );
    }

    @ParameterizedTest
    @CsvSource({
            "DOMESTIC, STANDARD, StandardDomesticShipping",
            "DOMESTIC, EXPRESS, DomesticExpressShipping",
            "INTERNATIONAL, STANDARD, InternationalStandardShipping",
            "INTERNATIONAL, EXPRESS, ExpressInternationalShipping"
    })
    void injectedFactorySelectsCorrectCalculator(
            Destination destination,
            Speed speed,
            String expectedCalculator) {

        ShippingCalculatorFactory factory =
                context.getBean(ShippingCalculatorFactory.class);

        ShippingRequest request =
                new ShippingRequest(destination, speed, 10.0);

        assertEquals(
                expectedCalculator,
                factory.getCalculator(request).getClass().getSimpleName()
        );
    }
}
