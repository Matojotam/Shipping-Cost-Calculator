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

The optional responsibilities were adjusted during the workshop, with Padma taking responsibility for bean creation logging and Tukue focusing on code reviews and verification.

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
- Added automated tests covering dependency injection and shipping calculations.

**Status:** Completed and merged.

### 4.4 Transfer Object Creation to IoC – Jay

- Refactored `Main.java` to use the Spring Application Context.
- Removed manual creation of application components.
- Retrieved and used the Spring-managed `ShippingService`.
- Verified that the original shipping calculations remained unchanged.

**Status:** Completed and merged.

### 4.5 Integration and Verification – Carl

- Led the team and managed the integration process throughout the workshop.
- Reviewed code submitted by team members before merging their pull requests.
- Verified application functionality and dependency management.
- Developed JUnit tests to verify the shipping service and application behaviour.
- Ensured that the individual implementations worked together.

**Status:** Completed and merged.

## 5. Optional Implementation

### 5.1 Additional Shipping Strategies and Bean Creation Logging – Padma

- Implemented Domestic Express Shipping.
- Implemented International Standard Shipping.
- Implemented bean creation logging using `@PostConstruct`.
- Extended the application to support four shipping strategies.

**Status:** Completed and merged.

### 5.2 Code Reviews and Verification – Tukue

- Reviewed the implementation of Spring Core tasks.
- Reviewed the additional shipping strategies.
- Reviewed bean lifecycle logging.
- Reviewed externalised pricing configuration.
- Reviewed Spring profile configurations for default, development and production environments.

**Status:** Completed.

### 5.3 Externalised Shipping Prices – Anas

- Moved shipping prices to `application.properties`.
- Configured property loading and constructor injection using `@Value`.
- Preserved the original default rates.
- Added an automated property override test.

**Status:** Completed and merged.

### 5.4 Development and Production Profiles – Jay

- Created development and production properties files.
- Configured environment-specific property loading using `@Profile`.
- Preserved the original shipping prices in the default and production environments.
- Updated both profile properties files to support all four shipping strategies.
- Added and extended three automated tests covering default, development and production environments.
- Verified that all automated tests and GitHub CI checks passed.

**Status:** Completed, tested and ready for final merge.

### 5.5 Final Integration and Testing – Carl

- Continued reviewing team implementations throughout the optional development phase.
- Reviewed code changes before integrating them into the main branch.
- Wrote JUnit tests to support application verification.
- Identified missing pricing configurations for the additional shipping strategies during profile integration.
- Coordinated the necessary corrections and final verification.
- Worked with Tukue during the final review process.

**Status:** Completed and ready for final merge.

## 6. Testing and Results

### 6.1 Original and Profile-Based Shipping Prices

| Destination | Speed | Weight | Original | Default | Development | Production |
|---|---|---|---:|---:|---:|---:|
| Domestic | Standard | 10 kg | 17.0 | 17.0 | 28.0 | 17.0 |
| International | Express | 15 kg | 92.5 | 92.5 | 105.0 | 92.5 |
| Domestic | Standard | 5 kg | 11.0 | 11.0 | 18.0 | 11.0 |
| International | Express | 20 kg | 115.0 | 115.0 | 130.0 | 115.0 |
| Domestic | Express | 10 kg | N/A | 45.0 | 45.0 | 45.0 |
| International | Standard | 10 kg | N/A | 15.0 | 15.0 | 15.0 |

The original shipping prices remain unchanged in the default and production environments.

The development environment uses the existing example prices from the property override test for the original two shipping strategies.

The additional shipping strategies use the same configured prices across all three environments.

All four shipping strategies were successfully verified through automated profile testing.

### 6.2 Automated Testing

The automated tests cover:

- Spring bean registration.
- Constructor-based dependency injection.
- Shipping service functionality.
- Externalised pricing configuration.
- All four shipping strategies.
- Default, development and production profile configurations.

| Test Result | Total |
|---|---:|
| Tests run | 18 |
| Passed | 18 |
| Failures | 0 |
| Errors | 0 |
| Skipped | 0 |

**Maven: BUILD SUCCESS**

**GitHub CI: All checks passed.**

The results were verified after integrating the additional shipping strategies into the Spring profiles feature branch.

## 7. Team Collaboration

The team collaborated using individual feature branches, regular commits, pull requests, code reviews and group discussions.

Responsibilities were distributed among team members, with dependent tasks coordinated throughout the workshop.

Team members reviewed each other's implementations, identified integration issues and worked together to resolve them.

The final implementation was verified through local automated testing and GitHub Actions CI.

## 8. Conclusion

The team successfully implemented all mandatory and optional Spring Core workshop requirements.

The application demonstrates Inversion of Control, bean registration, component scanning, constructor-based dependency injection, bean lifecycle logging, externalised pricing and environment-specific configuration.

The original shipping calculation logic has been preserved while extending the application to support four shipping strategies across default, development and production environments.

All 18 automated tests passed with zero failures, errors or skipped tests. All GitHub CI checks passed successfully.

The application and documentation are complete and ready for final merge and submission.