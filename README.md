# Building Compliance Engine

A Java-based rules engine that evaluates building data against predefined compliance criteria. This project simulates a realistic scenario for the BRE (Building Research Establishment) graduate program, showcasing object-oriented design, rule evaluation, and JSON data handling.

## Features

- Evaluate buildings against multiple compliance rules:
  - **Energy Efficiency**: Minimum score required.
  - **Carbon Emission**: Maximum CO₂ threshold.
  - **Safety Certification**: Required certificates must be present.
- Read building data from a `buildings.json` file.
- Extensible and maintainable OOP design.
- Unit-tested with JUnit 5.


## How to Run

1. Make sure Java 17 and Maven are installed.
2. Clone the repository:

```bash
git clone <your-repo-url>
cd building-compliance-engine

mvn clean compile
mvn exec:java



