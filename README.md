# Hospital Management

A Java-based hospital management system.

## Project Structure

```
hospital_management/
├── .mvn/wrapper/       # Maven wrapper files
├── src/                # Source code
├── .gitattributes
├── .gitignore
├── mvnw                # Maven wrapper script (Unix)
├── mvnw.cmd            # Maven wrapper script (Windows)
└── pom.xml             # Maven project configuration
```

## Prerequisites

- Java Development Kit (JDK)
- Maven (or use the included Maven wrapper)

## Getting Started

### Running with Maven Wrapper (Recommended)

**On Unix/Linux/Mac:**
```bash
./mvnw clean install
./mvnw spring-boot:run
```

**On Windows:**
```bash
mvnw.cmd clean install
mvnw.cmd spring-boot:run
```

### Running with Maven

If you have Maven installed:
```bash
mvn clean install
mvn spring-boot:run
```

## Building the Project

```bash
./mvnw clean package
```

This will create a JAR file in the `target/` directory.

