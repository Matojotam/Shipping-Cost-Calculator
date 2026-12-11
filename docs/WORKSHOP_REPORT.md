# Shipping Cost Calculator – Workshop Report

## Group 4 – Spring Core Workshop

## 1. Introduction

The purpose of this workshop is to refactor an existing Java Shipping Cost Calculator using Spring Core.

The objective is to replace manual object creation and dependency management with the Spring IoC Container while preserving the original shipping calculation logic.

## 2. Team Members and Responsibilities

### Mandatory Requirements

| Member | Responsibility |
|---|---|
| Anas | Spring Container Configuration |
| Padma | Spring Bean Registration |
| Tukue | Constructor-Based Dependency Injection |
| Jay | Transfer Object Creation to IoC and Documentation |
| Carl | Team Leader, Integration and Verification |

### Optional Requirements

| Member | Responsibility |
|---|---|
| Padma | Additional Shipping Strategies and Bean Creation Logging |
| Tukue | Code Reviews and Verification |
| Anas | Externalised Shipping Prices |
| Jay | Development and Production Profiles |
| Carl | Final Integration and Testing |

The revised responsibilities for bean creation logging and code reviews are subject to final team confirmation.

## 3. Application Architecture

The refactored application uses Spring Core to manage application components and their dependencies.

- `Main` – Starts the Spring Application Context.
- `ShippingService` – Handles shipping requests.
- `ShippingCalculatorFactory` – Selects the appropriate calculator.
- `ShippingCostCalculator` – Defines the calculator interface.
- Shipping calculator implementations – Calculate shipping costs.
- `ShippingRequest` – Contains shipping request information.
- `AppConfig` – Configures the Spring Container, component scanning, properties and profiles.

Spring manages application component creation and constructor-based dependency injection.

## 4. Mandatory Implementation

### 4.1 Spring Container Configuration – Anas

- Added the Spring Context dependency.
- Configured `@Configuration` and `@ComponentScan`.
- Configured GitHub Actions CI using Java 25 and Maven.

**Status:** Completed and merged.

### 4.2 Spring Bean Registration – Padma

- Registered shipping calculators and the factory using `@Component`.
- Registered the service using `@Service`.
- Added JUnit and a Spring bean registration test.

**Status:** Completed and merged.

### 4.3 Constructor-Based Dependency Injection – Tukue

- Verified and documented constructor-based dependency injection.
- Preserved the existing constructor structure and final dependency fields.
- Added seven test cases covering dependency injection and shipping calculations.

**Status:** Completed and merged.

### 4.4 Transfer Object Creation to IoC – Jay

- Refactored `Main.java` to use the Spring Application Context.
- Removed manual creation of application components.
- Retrieved and used the Spring-managed `ShippingService`.

**Status:** Completed and merged.

### 4.5 Integration and Verification – Carl

- Reviewed and integrated team pull requests.
- Verified application functionality and dependency management.
- Added integration tests for the shipping service.

**Status:** Mandatory integration completed.

## 5. Optional Implementation

### 5.1 Additional Shipping Strategies and Bean Creation Logging – Padma

- Domestic Express Shipping.
- International Standard Shipping.
- Bean creation logging using `@PostConstruct`.

**Status:** Awaiting implementation or integration confirmation.

### 5.2 Code Reviews and Verification – Tukue

- Review team implementations and pull requests.
- Verify code quality and application functionality.

**Status:** Ongoing.

### 5.3 Externalised Shipping Prices – Anas

- Moved shipping prices to `application.properties`.
- Configured property loading and constructor injection using `@Value`.
- Preserved the original default rates and added a property override test.

**Status:** Completed, merged and locally verified.

### 5.4 Development and Production Profiles – Jay

- Created development and production properties files.
- Configured environment-specific property loading using `@Profile`.
- Added three automated tests covering default, development and production prices.

**Status:** Implemented and locally verified. Awaiting integration.

### 5.5 Final Integration and Testing – Carl

- Integrate the optional implementations.
- Verify application functionality and automated test results.

**Status:** Pending final integration.

## 6. Testing and Results

### 6.1 Original and Profile-Based Shipping Prices

| Destination | Speed | Weight | Original | Default | Development | Production |
|---|---|---|---:|---:|---:|---:|
| Domestic | Standard | 10 kg | 17.0 | 17.0 | 28.0 | 17.0 |
| International | Express | 15 kg | 92.5 | 92.5 | 105.0 | 92.5 |
| Domestic | Standard | 5 kg | 11.0 | 11.0 | 18.0 | 11.0 |
| International | Express | 20 kg | 115.0 | 115.0 | 130.0 | 115.0 |

The original shipping prices remain unchanged in the default and production environments.

The development environment uses the existing example prices from the property override test.

All three environments executed successfully with exit code 0.

### 6.2 Automated Testing

| Test Class | Test Cases | Result |
|---|---:|---|
| SpringBeanRegistrationTest | 1 | Passed |
| ConstructorInjectionTest | 7 | Passed |
| ShippingServiceTest | 4 | Passed |
| ShippingPricingPropertiesTest | 1 | Passed |
| ShippingProfilesTest | 3 | Passed |
| **Total** | **16** | **Passed** |

**Maven: BUILD SUCCESS**

Results reflect local testing before final integration of all optional requirements.

## 7. Team Collaboration

The team collaborated using individual feature branches, regular commits, pull requests, code reviews and group discussions.

Responsibilities were distributed among team members, with dependent tasks coordinated throughout the workshop.

## 8. Conclusion

The mandatory Spring Core requirements have been implemented successfully, including Inversion of Control, bean registration, component scanning and constructor-based dependency injection.

The application preserves its original shipping calculation logic while supporting externalised pricing and environment-specific configuration.

All 16 automated tests passed locally.

The report will be finalised after the remaining optional requirements have been integrated and verified.