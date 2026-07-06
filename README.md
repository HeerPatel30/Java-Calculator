# Java Calculator Application

A simple Java project with comprehensive test cases, configured for Jenkins CI/CD pipeline and SonarQube code analysis.

## Prerequisites

- Java 25 (or compatible JDK)
- Maven 3.6 or higher
- Jenkins (for pipeline execution)
- SonarQube (for code quality analysis)

## Project Structure

```
.
├── src/
│   ├── main/java/com/example/app/
│   │   ├── Calculator.java        # Main calculator utility class
│   │   └── Main.java              # Application entry point
│   └── test/java/com/example/app/
│       └── CalculatorTest.java    # Comprehensive unit tests
├── pom.xml                        # Maven configuration
├── Jenkinsfile                    # Jenkins pipeline configuration
├── sonar-project.properties       # SonarQube configuration
└── README.md                      # This file
```

## Features

- **Java 25** configured in pom.xml
- **JUnit 5** for comprehensive unit testing
- **JaCoCo** plugin for code coverage analysis
- **SonarQube** integration for code quality metrics
- **Jenkins** pipeline for CI/CD automation
- **Maven Assembly** plugin for creating executable JAR files

## Building the Project

### Clean Build
```bash
mvn clean install
```

### Run Tests
```bash
mvn test
```

### Build with Test Reports
```bash
mvn clean install
```

### Generate Code Coverage Report
```bash
mvn jacoco:report
```

Coverage report will be available at: `target/site/jacoco/index.html`

## Running SonarQube Analysis

### Standalone SonarQube Scan
```bash
mvn clean install sonar:sonar \
  -Dsonar.projectKey=java-app \
  -Dsonar.projectName="Java App" \
  -Dsonar.host.url=http://localhost:9000 \
  -Dsonar.login=your-sonarqube-token
```

## Jenkins Pipeline

The project includes a declarative Jenkins pipeline (`Jenkinsfile`) with the following stages:

1. **Checkout** - Clones source code from repository
2. **Build** - Compiles the project
3. **Test** - Runs unit tests and generates coverage reports
4. **SonarQube Analysis** - Performs code quality analysis
5. **Build Artifact** - Creates executable JAR file

### Setting Up Jenkins Job

1. Create a new Pipeline job in Jenkins
2. Configure it to pull from your Git repository
3. Set the pipeline script path to `Jenkinsfile`
4. Configure SonarQube credentials:
   - Add environment variable `SONAR_HOST_URL`
   - Add environment variable `SONAR_TOKEN`

## Test Coverage

The project includes comprehensive unit tests:

- **Addition Tests** - 4 test cases
- **Subtraction Tests** - 3 test cases
- **Multiplication Tests** - 4 test cases
- **Division Tests** - 3 test cases (including exception handling)
- **Square Tests** - 3 test cases
- **Positive Check Tests** - 3 test cases

**Total: 20 test cases**

All tests use JUnit 5 with descriptive `@DisplayName` annotations and organized in nested test classes.

## Running the Application

```bash
mvn exec:java -Dexec.mainClass="com.example.app.Main"
```

Or after building the JAR:

```bash
java -jar target/java-app-1.0.0-jar-with-dependencies.jar
```

## SonarQube Metrics

The project is configured to report the following metrics to SonarQube:

- Line coverage
- Branch coverage
- Code duplication
- Code smells
- Bugs
- Vulnerabilities
- Security hotspots

## Java Version

This project requires **Java 25** and is configured to compile and run on Java 25.

To verify Java version:
```bash
java -version
javac -version
```

## License

MIT License

## Author

Generated for Jenkins and SonarQube integration demonstration.
