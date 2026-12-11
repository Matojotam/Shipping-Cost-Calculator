# Shipping Cost Calculator – Task Checklist

## Anas – Configure the Spring Container
- [x] Create the Spring configuration class.
- [x] Configure component scanning or Java-based bean configuration.
- [x] Set up the Spring Application Context.
- [x] Ensure Spring can discover and manage application components.

## Padma – Register Application Classes as Spring Beans (Wait for Anas)
- [x] Register shipping calculator implementations as Spring beans.
- [x] Register `ShippingCalculatorFactory` as a Spring bean.
- [x] Register `ShippingService` as a Spring bean.
- [x] Use appropriate annotations such as `@Component` and `@Service`.
- [x] Verify that Spring can create all required beans.

## Tukue – Implement Constructor-Based Dependency Injection (Based on PR #3)
- [x] Update `ShippingCalculatorFactory` to receive calculator implementations through its constructor.
- [x] Update `ShippingService` to receive `ShippingCalculatorFactory` through its constructor.
- [x] Use Spring to inject the required dependencies.
- [x] Remove unnecessary manual dependency assignments.
- [x] Verify that dependencies are correctly injected.

The existing single constructors and final dependency fields already provide constructor injection
once PR #3 registers the beans. Spring supplies all calculator beans to the factory and the factory
bean to the service; `@Autowired` is unnecessary for a single constructor. No additional manual
dependency assignments needed removal in these classes. `ConstructorInjectionTest` checks
dependency injection and shipping calculations.
Removing manual application wiring from `Main` was completed as part of Jay's task 4.

## Jay – Transfer Object Creation to the IoC Container
- [x] Refactor the `main` method.
- [x] Remove manual object creation for application components.
- [x] Initialize the Spring Application Context.
- [x] Retrieve `ShippingService` from the container.
- [x] Use the Spring-managed service to perform calculations.

## Carl – Integration and Verification (Wait for everyone)
- [x] Integrate the work from Users 1–4.
- [x] Verify that all required beans are registered.
- [x] Verify that constructor injection works correctly.
- [x] Verify that the factory selects the correct shipping calculator.
- [x] Test Standard Domestic Shipping.
- [x] Test Express International Shipping.
- [x] Confirm that shipping costs remain unchanged after refactoring.
- [x] Ensure the application runs successfully using Spring.

---

## Final Optional Tasks Checklist

### Padma
- [x] Two additional shipping strategies implemented.
- [x] Bean creation logging implemented using `@PostConstruct`.

### Tukue
- [x] Code review of additional shipping strategies.
- [x] Code review of bean lifecycle logging.
- [x] Code review of externalised pricing configuration.
- [x] Code review of Spring profile configurations (default, dev and prod).

### Anas
- [x] Shipping prices externalised using `application.properties` and `@Value`.

### Jay
- [x] Development and production Spring profiles implemented.
- [x] Profile pricing configuration supports all four shipping strategies.
- [x] Automated tests cover default, development and production environments.

### Carl
- [x] Optional implementations reviewed and tested.
- [x] Final integration of all optional features into main.

## Final Verification
- [x] All 18 automated tests passed locally.
- [x] Zero failures, errors or skipped tests.
- [x] Maven BUILD SUCCESS.
- [x] All GitHub CI checks passed.