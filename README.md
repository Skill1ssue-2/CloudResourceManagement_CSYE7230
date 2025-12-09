# Cloud Resource Management System

**Model-Driven Software Engineering Project**

[![GitHub Pages](https://img.shields.io/badge/GitHub-Pages-blue)](https://skill1ssue-2.github.io/CloudResourceManagement_CSYE7230/)

## Overview

A comprehensive cloud resource management system demonstrating model-driven development practices using Eclipse Modeling Framework (EMF), State Machine Compiler (SMC), and formal UML modeling.

[**View Live Demo →**](https://skill1ssue-2.github.io/CloudResourceManagement_CSYE7230/)

## Key Achievements

- **7,050 Lines of Code** - 61% automatically generated from UML models
- **139 Unit Tests** - 100% pass rate
- **21 OCL Constraints** - Formal data integrity validation
- **4 State Machines** - Complex lifecycle management
- **0 Critical Defects** - All quality gates passed

## Technologies

- Visual Paradigm 17.0 - UML modeling
- Eclipse EMF 2.35 - Code generation
- State Machine Compiler (SMC) 6.0
- Java 21 (LTS)
- Maven 3.9.6
- JUnit 5 Jupiter
- SonarQube 25.11
- PMD 6.55
- CodeScene

## Documentation

- [Project Report (PDF)](PROJECT_REPORT_Group%208.pdf)
- [Final Report (Markdown)](PROJECT_REPORT_FINAL.md)
- [Project Website](https://skill1ssue-2.github.io/CloudResourceManagement_CSYE7230/)

## Project Structure

```
CloudResourceManagement/
├── cloudmgmt/              # EMF-generated model code (3,500 LOC)
├── statemachine/           # SMC-generated state machine code (800 LOC)
├── demo/                   # Demo applications
├── docs/                   # Project documentation
├── static analysis/        # Code quality analysis results
├── index.html              # Showcase website
└── cloudResourceMgmt.vpp   # UML model
```

## Running the Project

```bash
# Build the project
mvn clean install

# Run tests
mvn test

# Run static analysis
mvn pmd:pmd sonar:sonar
```

## Author

**Yiyang Xu**
CSYE 7230 Software Engineering
Northeastern University

## License

This project is submitted as part of CSYE 7230 course requirements.

---

*Generated using model-driven development practices with Claude Code assistance*
