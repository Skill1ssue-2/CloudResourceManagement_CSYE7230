# Cloud Resource Management System - Demo Guide

## Overview

This project demonstrates a Cloud Resource Management System with state machine-based lifecycle management for compute instances. The system is built using:
- **Eclipse EMF** for model-driven development
- **State Machine Compiler (SMC)** for state machine code generation
- **Java 21** with Maven build system

## Project Structure

```
CloudResourceManagement/
├── cloudmgmt/              # EMF-generated model classes
├── statemachine/           # SMC-generated state machine classes
├── demo/                   # Demo application
├── old_cpp_backup/         # Backup of C++ generated code
├── docs/                   # Documentation files
├── pom.xml                 # Maven configuration
└── .editorconfig          # Code formatting configuration
```

## Quick Start

### Prerequisites
- Java 21 or higher
- Maven (or use the included Maven Wrapper)

### Running the Demo

1. **Compile the project:**
   ```bash
   ./mvnw clean compile
   ```

2. **Run the demo application:**
   ```bash
   ./mvnw exec:java -Dexec.mainClass="demo.CloudResourceDemo"
   ```

   Or use Maven directly:
   ```bash
   mvn exec:java -Dexec.mainClass="demo.CloudResourceDemo"
   ```

## Demo Scenarios

The demo application demonstrates three scenarios:

### 1. Normal Lifecycle
Shows the complete lifecycle of a compute instance:
- **PENDING** → provision() → **RUNNING**
- **RUNNING** → stop() → **STOPPED**
- **STOPPED** → start() → **RUNNING**
- **STOPPED** → terminate() → **TERMINATED**

### 2. Force Terminate
Demonstrates emergency shutdown:
- **RUNNING** → forceTerminate() → **TERMINATED**

### 3. Invalid Transition
Shows error handling for invalid state transitions:
- Attempting to stop() from PENDING state throws `TransitionUndefinedException`

## State Machine Diagram

```
    ┌─────────┐
    │ PENDING │ (Initial State)
    └────┬────┘
         │ provision() [resourcesAvailable && networkAttached]
         ▼
    ┌─────────┐
    │ RUNNING │◄────┐
    └────┬────┘     │
         │          │ start()
         │ stop()   │
         ▼          │
    ┌─────────┐    │
    │ STOPPED │────┘
    └────┬────┘
         │ terminate() [noActiveVolumes]
         ▼
    ┌────────────┐
    │ TERMINATED │ (Final State)
    └────────────┘
         ▲
         │ forceTerminate() (from RUNNING)
         │
```

## Key Components

### ComputeInstance
The main resource class with the following attributes:
- `cpu`: Number of CPU cores
- `memory`: Memory in MB
- `osType`: Operating system type
- `resourceId`: Unique identifier

### State Machine Methods
- `provision()`: Allocate resources and start instance
- `start()`: Start a stopped instance
- `stop()`: Stop a running instance
- `terminate()`: Clean shutdown and release resources
- `forceTerminate()`: Emergency shutdown from any state

### Guard Conditions
- `resourcesAvailable()`: Checks if CPU and memory are allocated
- `networkAttached()`: Checks if network is configured
- `noActiveVolumes()`: Checks if volumes can be safely released

## Building and Testing

### Full Build
```bash
./mvnw clean package
```

### Run Tests
```bash
./mvnw test
```

### Static Analysis
The project includes several static analysis tools:

**SonarQube:**
```bash
./mvnw sonar:sonar
```

**PMD:**
```bash
./mvnw pmd:pmd
```

**Checkstyle:**
```bash
./mvnw checkstyle:checkstyle
```

**SpotBugs:**
```bash
./mvnw spotbugs:check
```

## Development

### Code Formatting
The project uses EditorConfig for consistent code formatting. Most modern IDEs will automatically detect and apply these settings.

### Maven Wrapper
The project includes Maven Wrapper for consistent builds:
- `./mvnw` (Unix/Mac)
- `mvnw.cmd` (Windows)

This ensures everyone uses Maven 3.9.6 without requiring a separate installation.

## Expected Output

When you run the demo, you should see output similar to:

```
=================================================
Cloud Resource Management System - Demo
=================================================

Created Compute Instance:
  ID: vm-001
  CPU: 4 cores
  Memory: 8192 MB
  OS: Ubuntu 22.04 LTS
  Initial State: ComputeInstanceFSM.PENDING

--- Demo 1: Normal Lifecycle ---
Current State: ComputeInstanceFSM.PENDING

Provisioning instance...
Current State: ComputeInstanceFSM.RUNNING

Stopping instance...
Current State: ComputeInstanceFSM.STOPPED

Starting instance...
Current State: ComputeInstanceFSM.RUNNING

Stopping instance...
Current State: ComputeInstanceFSM.STOPPED

Terminating instance...
Current State: ComputeInstanceFSM.TERMINATED

--- Demo 2: Force Terminate ---
Created instance: vm-002
Current State: ComputeInstanceFSM.PENDING

Provisioning instance...
Current State: ComputeInstanceFSM.RUNNING

Force terminating instance...
Current State: ComputeInstanceFSM.TERMINATED

--- Demo 3: Invalid Transition ---
Created instance: vm-003
Current State: ComputeInstanceFSM.PENDING

Attempting invalid transition: stop() from PENDING state...
Expected error: TransitionUndefinedException
Message: State: ComputeInstanceFSM.PENDING, Transition: stop
State remained: ComputeInstanceFSM.PENDING

=================================================
Demo Complete!
=================================================
```

## Troubleshooting

### Compilation Errors
If you encounter compilation errors:
1. Ensure you're using Java 21 or higher: `java -version`
2. Clean the project: `./mvnw clean`
3. Rebuild: `./mvnw compile`

### Demo Not Running
If the demo doesn't run:
1. Verify the demo class is compiled: `ls -la target/classes/demo/`
2. Check the classpath: `./mvnw dependency:build-classpath`

## Additional Documentation

See the `docs/` folder for:
- Static analysis reports
- Code quality assessments
- Software configuration management guide
- C++ code comparison analysis

## License

This is an educational project for Software Modeling coursework.
