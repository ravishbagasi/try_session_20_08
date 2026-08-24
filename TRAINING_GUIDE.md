# Training Guide: Basic Framework Concepts

This project now demonstrates three beginner-friendly concepts:

1. Data-Driven / Hybrid Framework Design
2. Config Management using properties and YAML-style values
3. Design Patterns: Singleton, Factory, Builder

## 1. Data-Driven / Hybrid Framework Design

### What it means
A data-driven framework keeps test data outside the test logic. This makes the same test reusable for many input values.

### How this project shows it
- The test data is separated from the test class.
- The login test can use different values without changing the test body.

### Example
The project already has a simple data provider class in:
- src/test/java/dataProvider/TestData.java

You can explain:
- Test logic stays in the test class.
- Data lives in one place.
- A small change to data does not require rewriting test code.

## 2. Config Management

### What it means
Configuration values such as browser name, base URL, and timeout are kept outside the Java code so they can be changed easily.

### Files added
- src/test/resources/framework-config.properties
- src/test/resources/framework-config.yaml
- src/main/java/utils/ConfigManager.java

### Simple explanation
- properties files are simple key-value pairs.
- YAML is also human-readable and easy to understand.
- ConfigManager reads the file and gives easy access to the values.

### Example
In the test class:
- ConfigManager.getInstance().getProperty("browser")

This shows how the test can read values from a config file instead of hardcoding them.

## 3. Design Patterns

### Singleton Pattern
Used in ConfigManager.

Why it is useful:
- Only one shared instance is created.
- The same config values are reused across the framework.

### Builder Pattern
Used in TestConfig.

Why it is useful:
- Makes object creation simple and readable.
- Avoids writing many constructors with many parameters.

### Factory Pattern
A factory pattern is useful when you want one class to create objects for you.

In this basic demo, the idea is introduced conceptually:
- Instead of creating page objects directly everywhere,
- we can later create a PageObjectFactory class to centralize object creation.

## Suggested Teaching Flow

1. Start with the simple login test.
2. Show how hardcoded values make the test less flexible.
3. Introduce the config file and explain why externalizing values is useful.
4. Show how singleton helps share config across the framework.
5. Show how builder makes object creation easy.
6. End by explaining that this is the first step toward a hybrid framework.

## How to explain it to trainees

Use this simple story:
- The test should not know everything by heart.
- It should ask for the values from a config file.
- The framework should manage repeated objects smartly.
- The structure should be easy to extend as the project grows.
