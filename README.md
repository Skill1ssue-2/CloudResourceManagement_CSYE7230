# Cloud Resource Management System

**University Software Modeling Course - Model-Driven Development Project**

A comprehensive cloud resource management system demonstrating Model-Driven Development (MDD) principles using Eclipse EMF, OCL constraints, and State Machine Compiler (SMC).

---

## 📋 Table of Contents

- [Project Overview](#project-overview)
- [Features](#features)
- [Architecture](#architecture)
- [Technologies Used](#technologies-used)
- [Prerequisites](#prerequisites)
- [Installation & Setup](#installation--setup)
- [Building the Project](#building-the-project)
- [Running the Demo](#running-the-demo)
- [Project Structure](#project-structure)
- [OCL Constraints](#ocl-constraints)
- [State Machine](#state-machine)
- [Academic Deliverables](#academic-deliverables)
- [Future Enhancements](#future-enhancements)

---

## 🎯 Project Overview

This project implements a cloud resource management system that manages various types of cloud resources including:
- **Compute Instances** (Virtual Machines)
- **Containers** (Containerized applications)
- **Databases** (Managed database services)
- **Volumes** (Storage volumes)
- **Resource Pools** (Resource grouping and allocation)
- **Auto-Scalers** (Automatic scaling based on metrics)

The system demonstrates:
1. **Model-Driven Development**: UML models drive code generation
2. **OCL Constraints**: 26 constraints ensuring business rules
3. **State Machine Pattern**: Formal lifecycle management for compute instances
4. **EMF Integration**: Professional framework for model-based development

---

## ✨ Features

### 1. **OCL Constraint Validation (26 Constraints)**
- **Resource**: Cost validation, state checks, resource ID uniqueness, volume limits
- **ComputeInstance**: CPU bounds (1-96 cores), memory alignment (512 MB increments), state-based rules
- **Container**: Port range (1-65535), memory limits (128-8192 MB), image validation
- **Database**: Storage limits (10-10000 GB), connection limits (1-1000), engine validation
- **ResourcePool**: Capacity management, budget validation, resource count consistency
- **AutoScaler**: Instance bounds, target CPU range (10-90%), pool association
- **Volume**: Size limits (1-10240 GB), type validation, volume ID uniqueness

### 2. **State Machine Pattern**
Compute instances follow a formal state machine with 4 states:
- **PENDING**: Initial state, awaiting provisioning
- **RUNNING**: Active and processing workloads
- **STOPPED**: Halted but preserving configuration
- **TERMINATED**: Fully decommissioned

**Transitions**:
- `provision()`: PENDING → RUNNING (with guards: resourcesAvailable, networkAttached)
- `stop()`: RUNNING → STOPPED
- `start()`: STOPPED → RUNNING
- `terminate()`: STOPPED → TERMINATED (with guard: noActiveVolumes)
- `forceTerminate()`: RUNNING → TERMINATED (emergency shutdown)

### 3. **Auto-Scaling**
Automatically scales resources based on:
- Target CPU utilization (10-90%)
- Min/max instance bounds
- Budget constraints
- Resource pool capacity

### 4. **Resource Management**
- Volume attachment/detachment
- Resource pooling with regional support
- Cost tracking and billing simulation
- Metric collection

---

## 🏗 Architecture

### Model-Driven Development Flow

```
UML Class Diagram (cloudResourceMgmt.vpp)
    ↓
Ecore Model (cloudResourceManagement.ecore)
    ↓
Eclipse EMF Code Generation
    ↓
Java Interfaces + Implementations + Validators
```

### State Machine Flow

```
State Diagram (ComputeInstance.sm)
    ↓
State Machine Compiler (SMC)
    ↓
ComputeInstanceContext.java (FSM implementation)
    ↓
Integration with EMF (ComputeInstanceImpl.java)
```

### Package Structure

```
cloudmgmt/
├── (interfaces)          # EMF-generated domain interfaces
│   ├── Resource.java
│   ├── ComputeInstance.java
│   ├── Container.java
│   ├── Database.java
│   ├── ResourcePool.java
│   ├── AutoScaler.java
│   ├── Volume.java
│   └── (enums): ResourceState, DatabaseEngine, VolumeType
│
├── impl/                 # EMF-generated implementations
│   ├── ResourceImpl.java
│   ├── ComputeInstanceImpl.java (+ state machine integration)
│   ├── ContainerImpl.java
│   ├── DatabaseImpl.java
│   └── ...
│
└── util/                 # EMF-generated utilities
    ├── CloudResourceManagementValidator.java (26 OCL constraints)
    ├── CloudResourceManagementSwitch.java (Visitor pattern)
    └── CloudResourceManagementAdapterFactory.java

statemachine/
├── ComputeInstance.sm               # State machine definition
├── ComputeInstanceContext.java      # SMC-generated FSM
└── FSMContext.java, State.java      # SMC framework

demo/
└── CloudResourceDemo.java           # Demonstration application
```

---

## 🛠 Technologies Used

| Technology | Version | Purpose |
|------------|---------|---------|
| **Java** | 21 | Programming language |
| **Eclipse EMF** | 2.35.0 | Model-driven framework |
| **Eclipse OCL** | 3.18.0 | Constraint validation |
| **State Machine Compiler (SMC)** | 6.x | State machine generation |
| **Maven** | 3.x | Build automation |
| **JUnit** | 5.10.1 | Unit testing |
| **Visual Paradigm** | Latest | UML modeling |

---

## 📋 Prerequisites

- **Java Development Kit (JDK) 21** or higher
- **Maven 3.6+** (optional if using IntelliJ IDEA)
- **IntelliJ IDEA** (recommended) or Eclipse IDE
- **Git** (for version control)

---

## 🚀 Installation & Setup

### Option 1: Using IntelliJ IDEA (Recommended)

1. **Clone/Download the Project**
   ```bash
   cd E:\BrowserDownload\cloudResourceMgmt
   ```

2. **Open in IntelliJ IDEA**
   - File → Open → Select `E:\BrowserDownload\cloudResourceMgmt`
   - IntelliJ will auto-detect `pom.xml`
   - Click **"Import Maven Project"** when prompted
   - Wait for dependencies to download (first time: ~2-3 minutes)

3. **Verify Setup**
   - Check that no red errors appear in the editor
   - EMF dependencies should resolve automatically

### Option 2: Using Maven Command Line

1. **Install Maven** (if not already installed)
   - Download from: https://maven.apache.org/download.cgi
   - Add Maven `bin/` to system PATH

2. **Download Dependencies**
   ```bash
   cd E:\BrowserDownload\cloudResourceMgmt
   mvn dependency:resolve
   ```

3. **Verify Installation**
   ```bash
   mvn validate
   ```

---

## 🔨 Building the Project

### Using IntelliJ IDEA
1. **Build → Build Project** (Ctrl+F9)
2. Wait for compilation to complete
3. Check "Build" output window for errors

### Using Maven
```bash
# Clean previous builds
mvn clean

# Compile all source files
mvn compile

# Run tests (once test suite is created)
mvn test

# Package as JAR
mvn package
```

**Output**: `target/cloud-resource-management-1.0-SNAPSHOT.jar`

---

## ▶ Running the Demo

### Using IntelliJ IDEA
1. Navigate to `demo/CloudResourceDemo.java`
2. Right-click → **Run 'CloudResourceDemo.main()'**
3. View output in the "Run" console

### Using Maven
```bash
mvn exec:java -Dexec.mainClass="demo.CloudResourceDemo"
```

### Using Compiled JAR
```bash
java -jar target/cloud-resource-management-1.0-SNAPSHOT.jar
```

---

## 📂 Project Structure

```
E:\BrowserDownload\cloudResourceMgmt\
│
├── cloudmgmt/                          # EMF-generated domain model
│   ├── *.java                          # Domain interfaces
│   ├── impl/                           # Implementation classes
│   │   └── ComputeInstanceImpl.java    # With state machine integration
│   └── util/
│       └── CloudResourceManagementValidator.java  # OCL validation
│
├── statemachine/                       # State machine code
│   ├── ComputeInstance.sm              # SMC state definition
│   ├── ComputeInstanceContext.java     # Generated FSM
│   └── FSM*.java                       # SMC framework
│
├── demo/                               # Demo application
│   └── CloudResourceDemo.java          # Main demonstration
│
├── old_visual_paradigm_backup/         # Backup of old code (reference only)
│
├── cloudResourceManagement.ecore       # Ecore model
├── cloudResourceManagement.genmodel    # EMF generator model
├── cloudResourceMgmt.vpp               # Visual Paradigm UML project
├── diagram.png                         # State machine diagram
├── pom.xml                             # Maven build configuration
├── README.md                           # This file
├── INTEGRATION_SUMMARY.md              # Technical integration notes
└── TODO_REMAINING_WORK.md              # Development tracking
```

---

## 📐 OCL Constraints

### Resource Constraints (5)
```ocl
-- Cost must be non-negative
validCostPerHour: self.costPerHour >= 0.0

-- State must be set
stateNotNull: self.state <> null

-- Resource ID must be non-empty
validResourceId: self.resourceId <> null and self.resourceId.size() > 0

-- Resource IDs must be unique
uniqueResourceId: Resource.allInstances()->forAll(r | r <> self implies r.resourceId <> self.resourceId)

-- Maximum 8 volumes per resource
maxVolumes: self.volumes->size() <= 8
```

### ComputeInstance Constraints (4)
```ocl
-- CPU between 1 and 96 cores
validCPU: self.cpu >= 1 and self.cpu <= 96

-- Memory must be >= 512 MB and multiple of 512
validMemory: self.memory >= 512 and self.memory mod 512 = 0

-- Running instances must have allocated resources
runningRequiresResources: self.state = ResourceState::RUNNING
                           implies (self.cpu > 0 and self.memory > 0)

-- Terminated instances cannot have volumes
terminatedNoVolumes: self.state = ResourceState::TERMINATED
                      implies self.volumes->isEmpty()
```

### Container Constraints (3)
```ocl
-- Port must be valid TCP/UDP port
validPort: self.port >= 1 and self.port <= 65535

-- Memory between 128 MB and 8 GB
validMaxMemory: self.maxMemory >= 128 and self.maxMemory <= 8192

-- Image name must be specified
validImage: self.image <> null and self.image.size() > 0
```

### Database Constraints (3)
```ocl
-- Storage between 10 GB and 10 TB
validStorage: self.storageGB >= 10 and self.storageGB <= 10000

-- Connection limit between 1 and 1000
validConnections: self.maxConnections >= 1 and self.maxConnections <= 1000

-- Database engine must be specified
engineNotNull: self.engine <> null
```

### ResourcePool Constraints (4)
```ocl
-- Current resources must not exceed capacity
resourceLimit: self.currentResources <= self.maxResources

-- Resource count must be non-negative
nonNegativeResources: self.currentResources >= 0

-- Budget must be positive
budgetPositive: self.budgetLimit > 0

-- Resource count must match collection size
resourceCountMatch: self.currentResources = self.resources->size()
```

### AutoScaler Constraints (4)
```ocl
-- Min instances >= 1 and <= max instances
validBounds: self.minInstances >= 1 and self.minInstances <= self.maxInstances

-- Max instances capped at 100
maxInstanceLimit: self.maxInstances <= 100

-- Target CPU between 10% and 90%
validTargetCPU: self.targetCPU >= 10 and self.targetCPU <= 90

-- Must have associated resource pool
hasResourcePool: self.resourcePool <> null
```

### Volume Constraints (3)
```ocl
-- Size between 1 GB and 10 TB
validSize: self.size >= 1 and self.size <= 10240

-- Volume type must be specified
typeNotNull: self.type <> null

-- Volume IDs must be unique
uniqueVolumeId: Volume.allInstances()->forAll(v | v <> self implies v.volumeId <> self.volumeId)
```

---

## 🔄 State Machine

### States

| State | Description | Entry Action | Do Action | Exit Action |
|-------|-------------|-------------|-----------|-------------|
| **PENDING** | Awaiting provisioning | initializeInstance() | - | - |
| **RUNNING** | Active and processing | startBilling() | collectMetrics() | stopBilling() |
| **STOPPED** | Halted but preserved | - | releaseComputeResources() | - |
| **TERMINATED** | Fully decommissioned | releaseAllResources() | - | - |

### Transitions

```
PENDING --[provision() when resourcesAvailable && networkAttached]--> RUNNING

RUNNING --[stop()]--> STOPPED

STOPPED --[start()]--> RUNNING

STOPPED --[terminate() when noActiveVolumes]--> TERMINATED

RUNNING --[forceTerminate()]--> TERMINATED
```

### Guard Conditions

- **resourcesAvailable**: `cpu > 0 && memory > 0`
- **networkAttached**: Network configuration is valid
- **noActiveVolumes**: `volumes.isEmpty()`

### State Diagram

See `diagram.png` for visual representation.

---

## 🎓 Academic Deliverables

| Deliverable | Status | Evidence |
|-------------|--------|----------|
| **UML Class Diagram** | ✅ Complete | `cloudResourceMgmt.vpp` |
| **UML State Diagram** | ✅ Complete | `ComputeInstance.sm`, `diagram.png` |
| **OCL Constraints** | ✅ 26 Implemented | `CloudResourceManagementValidator.java` |
| **Code Generation** | ✅ Complete | EMF-generated code in `cloudmgmt/` |
| **State Machine Pattern** | ✅ Complete | `statemachine/` + integration in `ComputeInstanceImpl.java` |
| **Working Demo** | ✅ Complete | `demo/CloudResourceDemo.java` |
| **Documentation** | ✅ Complete | This README + JavaDoc comments |
| **Formal Methods** | ✅ Complete | SMC (formal state machine) + OCL (formal constraints) |

---

## 📊 Demo Application Output

The demo application demonstrates:

### Part 1: OCL Validation (16 tests)
- ✓ Valid configurations for all resource types
- ✗ Invalid configurations showing constraint violations
- Examples: CPU out of range, invalid ports, budget violations, etc.

### Part 2: State Machine (2 scenarios)
- Complete lifecycle: PENDING → RUNNING → STOPPED → TERMINATED
- Force terminate: RUNNING → TERMINATED

### Part 3: Auto-Scaling
- Configuration of auto-scaler with min/max bounds
- Simulation of scale-up/scale-down scenarios
- Integration with resource pools

### Part 4: Complex Scenario
- Multi-tier application deployment
- 3 web servers (compute instances)
- 5 application services (containers)
- 2 databases (primary + replica)
- Auto-scaler configuration
- Cost calculations

**Expected Output**: ~150-200 lines showing validation results, state transitions, and deployment summaries.

---

## 🔮 Future Enhancements

### Potential Extensions
1. **Persistence Layer**
   - XMI serialization for saving/loading resource configurations
   - Database integration (PostgreSQL/MySQL)

2. **Advanced Auto-Scaling**
   - Multiple metrics (CPU, memory, network)
   - Predictive scaling using historical data
   - Cost optimization algorithms

3. **Monitoring & Metrics**
   - Real metric collection
   - Grafana/Prometheus integration
   - Alert system for threshold violations

4. **Multi-Region Support**
   - Cross-region replication
   - Geographic load balancing
   - Disaster recovery

5. **Security Features**
   - Access control (RBAC)
   - Encryption for volumes
   - Network security groups

6. **GUI Interface**
   - Web-based dashboard (React/Angular)
   - Resource topology visualization
   - Real-time monitoring

7. **Testing**
   - JUnit test suite for all validators
   - State machine test coverage
   - Integration tests

---

## 📝 Development Notes

### Code Generation
- **DO NOT** edit files marked with `@generated` - they will be overwritten
- **DO** edit files marked with `@generated NOT` - these are safe for customization
- EMF code in `cloudmgmt/` is generated from `cloudResourceManagement.ecore`
- SMC code in `statemachine/` is generated from `ComputeInstance.sm`

### Regenerating Code
If UML model changes:
```bash
# Regenerate EMF code from .ecore
1. Open cloudResourceManagement.genmodel in Eclipse EMF
2. Right-click model root → Generate All

# Regenerate state machine
1. Modify ComputeInstance.sm
2. Run: smc -java ComputeInstance.sm
```

### Known Issues
- Some IDE errors are expected before Maven dependencies load
- `ResourcePool.setRegion()` may show as missing (EMF generation issue)
- First Maven build may take 2-3 minutes to download dependencies

---

## 👥 Contributors

- **Student**: [Your Name]
- **Course**: Software Modeling
- **Institution**: [University Name]
- **Academic Year**: 2025
- **Submission Date**: November 25, 2025

---

## 📄 License

This is an academic project for educational purposes.

---

## 📞 Support

For questions or issues:
1. Check `INTEGRATION_SUMMARY.md` for technical details
2. Review `TODO_REMAINING_WORK.md` for known issues
3. Consult Eclipse EMF documentation: https://www.eclipse.org/modeling/emf/
4. Consult SMC documentation: http://smc.sourceforge.net/

---

## 🙏 Acknowledgments

- Eclipse Modeling Framework (EMF) team
- State Machine Compiler (SMC) project
- Visual Paradigm for UML modeling tools
- University faculty for project guidance

---

**Generated with**: Claude Code Integration Assistant
**Last Updated**: November 15, 2025
**Version**: 1.0
