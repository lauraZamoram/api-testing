# API Automation Task

This project is a Maven-based API automation framework built in Java, designed to test RESTful APIs for user management. It utilizes Rest-Assured for API testing, JUnit for test execution, and Lombok for reducing boilerplate code.

## Prerequisites

- Java 21 
- Maven 3.6 or higher

## Project Structure

```
api-automation-task/
├── .gitignore
├── pom.xml
├── README.md
├── src/
│   ├── main/
│   │   └── java/
│   │       ├── data/
│   │       │   └── UserServiceData.java
│   │       ├── objects/
│   │       │   ├── Address.java
│   │       │   ├── Company.java
│   │       │   ├── Geo.java
│   │       │   └── User.java
│   │       ├── services/
│   │       │   └── UserService.java
│   │       └── utils/
│   │           ├── TestDataReader.java
│   │           └── factories/
│   │               └── UserFactory.java
│   └── test/
│       ├── java/
│       │   ├── data/
│       │   │   └── Messages.java
│       │   └── tests/
│       │       └── ApiUserTests.java
│       └── resources/
│           ├── dev.properties
│           ├── qa.properties
│           ├── junit-platform.properties
│           ├── log4j2.xml
│           ├── negative-data-id.csv
│           └── positive-data-id.csv
└── target/
```

### Key Components

- **data/**: Contains data constants and expected results for tests.
- **objects/**: POJOs representing API response objects (User, Address, Company, Geo).
- **services/**: Service classes for API interactions (e.g., UserService for CRUD operations).
- **utils/**: Utility classes including factories for object creation and test data readers for properties files.
- **tests/**: JUnit test classes for API method testing.

## Configuration

The project uses properties files for environment-specific configurations:

- `src/test/resources/dev.properties`: Development environment settings
- `src/test/resources/qa.properties`: QA environment settings


## Dependencies

- **Lombok**: For reducing boilerplate code (e.g., getters, setters).
- **JUnit Jupiter**: For unit testing.
- **Rest-Assured**: For API testing and validation.
- **Gson**: For JSON serialization/deserialization.

## Running Tests

1. Clone the repository: https://autocode.git.epam.com/laura_zamora/api-automation-task.git.
2. Navigate to the project directory.
3. Run `mvn clean test` to execute all tests.

### Specific Test Commands

- Run all tests: `mvn test`
- Run specific test class: `mvn test -Dtest=GETapiMethodTests`

### Specific Test Environments

- Run development environment: `mvn clean test -Denvironment=dev`
- Run qa environment: `mvn clean test -Denvironment=qa`



## API Endpoints Implemented and tested

The project implements and tests user-related API endpoints:

- GET /users: Retrieve all users
- GET /users/{id}: Retrieve a specific user by ID
- POST /users: Create a new user
- PUT /users/{id}: Update an existing user
- DELETE /users/{id}: Delete a user

## Build and Package

- Compile: `mvn compile`
- Package: `mvn package`
- Clean: `mvn clean`

## Contributing

1. Fork the repository.
2. Create a feature branch.
3. Commit your changes.
4. Push to the branch.
5. Create a Pull Request.

## License

This project is licensed under the MIT License.
