# BDD REST API Testing Framework

This project implements a Behavior-Driven Development (BDD) testing framework for REST API testing using Cucumber, Rest-Assured, and Maven.

## Features

- **BDD Testing**: Uses Cucumber for behavior-driven development with Gherkin syntax
- **REST API Testing**: Rest-Assured library for API testing
- **Logging**: Automatic request/response logging with timestamps
- **Hooks**: Automated test data setup using Cucumber hooks
- **Maven Build**: Maven-based project structure and dependency management

## Project Structure

```
src/
├── main/java/
│   └── pojo/                 # POJO classes for API request/response
├── test/
│   ├── java/
│   │   ├── stepDefinitions/  # Cucumber step definitions
│   │   ├── resources/        # Utility classes and test data builders
│   │   └── features/         # Gherkin feature files
│   └── resources/            # Configuration files
```

## Prerequisites

- Java 21
- Maven 3.x
- IDE (IntelliJ IDEA recommended)

## Dependencies

- **Cucumber**: BDD testing framework
- **Rest-Assured**: REST API testing library
- **Jackson**: JSON processing
- **JUnit**: Test runner

## Running Tests

### Run All Tests
```bash
mvn test
```

### Run Specific Tagged Tests
```bash
mvn test -Dcucumber.filter.tags="@DeletePlace"
```

## Test Scenarios

The framework includes the following test scenarios:

1. **Add Place**: Creates a new place via POST request
2. **Get Place**: Retrieves place details via GET request
3. **Delete Place**: Removes a place via DELETE request

## Configuration

### Global Properties
Configuration is managed through `src/test/java/resources/GlobalProperties.properties`:

```properties
baseUri=https://rahulshettyacademy.com/maps/api/place/add/json
```

### Logging
- Request/response logs are automatically saved to `log.txt`
- Each request is timestamped for debugging
- Log file is in append mode to preserve test history

## Key Components

### StepDefinitions
- `StepDefinitions.java`: Main step definitions for API operations
- `Hooks.java`: Test setup and teardown hooks

### Utilities
- `Utils.java`: Common utilities for request specifications and JSON parsing
- `TestDataBuilder.java`: Test data factory for API payloads

### POJO Classes
- `AddPlace.java`: POJO for add place API requests
- `Location.java`: POJO for location data

## Example Feature File

```gherkin
Feature: Place Validation

  Scenario: Add and verify place
    Given Add Place Payload with "House" "English" "Australia"
    When user calls "ADD_PLACE" with "POST" http request
    Then Api call got success with status code 200
    And "status" in response body is "OK"
```

## Hooks Implementation

The framework uses `@Before("@DeletePlace")` hook to automatically:
1. Create a test place if no placeId exists
2. Verify the place creation
3. Ensure test data is available for delete operations

## Logging Format

```
=== 2026-02-28 12:39:15.123 === NEW REQUEST ===
[Request details and response logs]
```

## Troubleshooting

### Common Issues

1. **Package Name Errors**: Ensure package declarations match directory structure
2. **Missing Dependencies**: Run `mvn clean install` to resolve dependencies
3. **Configuration Issues**: Check `GlobalProperties.properties` file

### Debug Mode

Enable detailed logging by checking the `log.txt` file after test execution.

## Contributing

1. Add new feature files in `src/test/java/features/`
2. Implement step definitions in `stepDefinitions` package
3. Add utility methods in `Utils.java` as needed
4. Update POJO classes for new API endpoints

## Reports

Test results are displayed in Maven Surefire format:
- Number of tests run
- Pass/fail status
- Execution time
- Error details (if any)
