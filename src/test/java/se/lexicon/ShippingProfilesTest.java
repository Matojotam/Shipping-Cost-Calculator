package se.lexicon;

import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import se.lexicon.config.AppConfig;
import se.lexicon.model.Destination;
import se.lexicon.model.ShippingRequest;
import se.lexicon.model.Speed;
import se.lexicon.service.ShippingService;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ShippingProfilesTest {

    @Test
    void shouldUseDefaultPrices() {
        verifyPrices(null, 17.0, 92.5, 11.0, 115.0, 45.0, 15.0);
    }

    @Test
    void shouldUseDevelopmentPrices() {
        verifyPrices("dev", 28.0, 105.0, 18.0, 130.0, 45.0, 15.0);
    }

    @Test
    void shouldUseProductionPrices() {
        verifyPrices("prod", 17.0, 92.5, 11.0, 115.0, 45.0, 15.0);
    }

    private void verifyPrices(
            String profile,
            double domesticStandard,
            double internationalExpress,
            double lightDomestic,
            double heavyInternational,
            double domesticExpress,
            double internationalStandard) {

        try (AnnotationConfigApplicationContext context =
                     new AnnotationConfigApplicationContext()) {

            if (profile != null) {
                context.getEnvironment().setActiveProfiles(profile);
            } else {
                context.getEnvironment().setActiveProfiles();
            }

            context.register(AppConfig.class);
            context.refresh();

            ShippingService service =
                    context.getBean(ShippingService.class);

            assertEquals(domesticStandard, service.quote(
                    new ShippingRequest(
                            Destination.DOMESTIC,
                            Speed.STANDARD, 10.0)), 0.000001);

            assertEquals(internationalExpress, service.quote(
                    new ShippingRequest(
                            Destination.INTERNATIONAL,
                            Speed.EXPRESS, 15.0)), 0.000001);

            assertEquals(lightDomestic, service.quote(
                    new ShippingRequest(
                            Destination.DOMESTIC,
                            Speed.STANDARD, 5.0)), 0.000001);

            assertEquals(heavyInternational, service.quote(
                    new ShippingRequest(
                            Destination.INTERNATIONAL,
                            Speed.EXPRESS, 20.0)), 0.000001);

            // Additional shipping strategies
            assertEquals(domesticExpress, service.quote(
                    new ShippingRequest(
                            Destination.DOMESTIC,
                            Speed.EXPRESS, 10.0)), 0.000001);

            assertEquals(internationalStandard, service.quote(
                    new ShippingRequest(
                            Destination.INTERNATIONAL,
                            Speed.STANDARD, 10.0)), 0.000001);
        }
    }
}