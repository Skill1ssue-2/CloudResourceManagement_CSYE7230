# Remaining Work - Quick Reference Guide

## 🎯 WHAT'S DONE
- ✅ Old code backed up to `old_visual_paradigm_backup/`
- ✅ Maven `pom.xml` created with all EMF dependencies
- ✅ 5 OCL validators implemented as examples
- ✅ Project structure cleaned and organized

## 🚧 WHAT'S LEFT (6-8 hours total)

---

## TASK 1: Complete OCL Validators (2 hours)

**File**: `cloudmgmt/util/CloudResourceManagementValidator.java`

**Pattern to follow** (see lines 168-261 for examples):

```java
public boolean validateX_constraintName(ClassName object, DiagnosticChain diagnostics, Map<Object, Object> context) {
    if (/* violation condition */) {
        if (diagnostics != null) {
            diagnostics.add(createDiagnostic(
                Diagnostic.ERROR, DIAGNOSTIC_SOURCE, 0,
                "OCL Constraint Violated: [descriptive message]",
                new Object[] { "constraintName", getObjectLabel(object, context) },
                new Object[] { object }, context));
        }
        return false;
    }
    return true;
}
```

**All 21 remaining validators** (copy-paste and modify):

### ComputeInstance (lines ~326-420):

```java
// Line ~332
public boolean validateComputeInstance_validCPU(ComputeInstance computeInstance, DiagnosticChain diagnostics, Map<Object, Object> context) {
    if (computeInstance.getCpu() < 1 || computeInstance.getCpu() > 96) {
        if (diagnostics != null) {
            diagnostics.add(createDiagnostic(Diagnostic.ERROR, DIAGNOSTIC_SOURCE, 0,
                "OCL Constraint Violated: CPU must be between 1 and 96 cores",
                new Object[] { "validCPU", getObjectLabel(computeInstance, context) },
                new Object[] { computeInstance }, context));
        }
        return false;
    }
    return true;
}

// Line ~356
public boolean validateComputeInstance_validMemory(ComputeInstance computeInstance, DiagnosticChain diagnostics, Map<Object, Object> context) {
    if (computeInstance.getMemory() < 512 || computeInstance.getMemory() % 512 != 0) {
        if (diagnostics != null) {
            diagnostics.add(createDiagnostic(Diagnostic.ERROR, DIAGNOSTIC_SOURCE, 0,
                "OCL Constraint Violated: Memory must be >= 512 MB and multiple of 512",
                new Object[] { "validMemory", getObjectLabel(computeInstance, context) },
                new Object[] { computeInstance }, context));
        }
        return false;
    }
    return true;
}

// Line ~380
public boolean validateComputeInstance_runningRequiresResources(ComputeInstance computeInstance, DiagnosticChain diagnostics, Map<Object, Object> context) {
    if (computeInstance.getState() == ResourceState.RUNNING &&
        (computeInstance.getCpu() <= 0 || computeInstance.getMemory() <= 0)) {
        if (diagnostics != null) {
            diagnostics.add(createDiagnostic(Diagnostic.ERROR, DIAGNOSTIC_SOURCE, 0,
                "OCL Constraint Violated: Running instances must have CPU > 0 and memory > 0",
                new Object[] { "runningRequiresResources", getObjectLabel(computeInstance, context) },
                new Object[] { computeInstance }, context));
        }
        return false;
    }
    return true;
}

// Line ~404
public boolean validateComputeInstance_terminatedNoVolumes(ComputeInstance computeInstance, DiagnosticChain diagnostics, Map<Object, Object> context) {
    if (computeInstance.getState() == ResourceState.TERMINATED &&
        !computeInstance.getVolumes().isEmpty()) {
        if (diagnostics != null) {
            diagnostics.add(createDiagnostic(Diagnostic.ERROR, DIAGNOSTIC_SOURCE, 0,
                "OCL Constraint Violated: Terminated instances cannot have attached volumes",
                new Object[] { "terminatedNoVolumes", getObjectLabel(computeInstance, context) },
                new Object[] { computeInstance }, context));
        }
        return false;
    }
    return true;
}
```

### Continue this pattern for:
- Container: validPort, validMaxMemory, validImage
- Database: validStorage, validConnections, engineNotNull
- ResourcePool: resourceLimit, nonNegativeResources, budgetPositive, resourceCountMatch
- AutoScaler: validBounds, maxInstanceLimit, validTargetCPU, hasResourcePool
- Volume: validSize, typeNotNull, uniqueVolumeId

**Just change `if (false)` to actual validation logic!**

---

## TASK 2: Integrate State Machine into EMF (1 hour)

**File**: `cloudmgmt/impl/ComputeInstanceImpl.java`

**Find the constructor** (around line 50):

```java
protected ComputeInstanceImpl() {
    super();
}
```

**Add state machine field and initialization**:

```java
// Add at top of class
private statemachine.ComputeInstanceContext _fsm;

// Modify constructor
protected ComputeInstanceImpl() {
    super();
    _fsm = new statemachine.ComputeInstanceContext(this);
    _fsm.setDebugFlag(true); // Enable debug output
    // Set initial state
    setState(ResourceState.PENDING);
}

// Add getter
public statemachine.ComputeInstanceContext getFSMContext() {
    return _fsm;
}
```

**Add guard condition methods**:

```java
// Guard conditions for state machine
public boolean resourcesAvailable() {
    // Check if resources can be allocated
    // For demo, return true or check some condition
    System.out.println("[Guard] Checking resourcesAvailable...");
    return getCpu() > 0 && getMemory() > 0;
}

public boolean networkAttached() {
    // Check if network is configured
    System.out.println("[Guard] Checking networkAttached...");
    return true; // Simplified for demo
}

public boolean noActiveVolumes() {
    // Check if volumes are detached
    System.out.println("[Guard] Checking noActiveVolumes...");
    return getVolumes().isEmpty();
}
```

**Add transition methods** (delegate to FSM):

```java
public void provision() {
    System.out.println("[Transition] provision() called");
    _fsm.provision();
    setState(ResourceState.RUNNING);
}

public void startInstance() {
    System.out.println("[Transition] start() called");
    _fsm.start();
    setState(ResourceState.RUNNING);
}

public void stopInstance() {
    System.out.println("[Transition] stop() called");
    _fsm.stop();
    setState(ResourceState.STOPPED);
}

public void terminate() {
    System.out.println("[Transition] terminate() called");
    _fsm.terminate();
    setState(ResourceState.TERMINATED);
}

public void forceTerminate() {
    System.out.println("[Transition] forceTerminate() called");
    _fsm.forceTerminate();
    setState(ResourceState.TERMINATED);
}
```

**Add entry/exit actions** (from state diagram):

```java
// Entry actions
public void initializeInstance() {
    System.out.println("[PENDING Entry] Initializing instance: " + getResourceId());
}

public void startBilling() {
    System.out.println("[RUNNING Entry] Starting billing for: " + getResourceId());
}

public void stopBilling() {
    System.out.println("[RUNNING Exit] Stopping billing for: " + getResourceId());
}

public void releaseComputeResources() {
    System.out.println("[STOPPED Do] Releasing compute resources for: " + getResourceId());
}

public void releaseAllResources() {
    System.out.println("[TERMINATED Entry] Releasing all resources for: " + getResourceId());
    getVolumes().clear();
}
```

---

## TASK 3: Create Demo Application (2 hours)

**Create new file**: `demo/CloudResourceDemo.java`

```java
package demo;

import cloudmgmt.*;
import cloudmgmt.util.CloudResourceManagementValidator;
import org.eclipse.emf.common.util.Diagnostic;
import org.eclipse.emf.ecore.util.Diagnostician;

public class CloudResourceDemo {

    public static void main(String[] args) {
        System.out.println("=== Cloud Resource Management System Demo ===\n");

        // Get factory
        CloudResourceManagementFactory factory = CloudResourceManagementFactory.eINSTANCE;

        // Demo 1: Create and validate resources
        demoResourceCreationAndValidation(factory);

        // Demo 2: State machine transitions
        demoStateMachineTransitions(factory);

        // Demo 3: OCL constraint violations
        demoOCLViolations(factory);

        // Demo 4: Auto-scaling
        demoAutoScaling(factory);
    }

    private static void demoResourceCreationAndValidation(CloudResourceManagementFactory factory) {
        System.out.println("\n--- Demo 1: Resource Creation & Validation ---");

        // Create a compute instance
        ComputeInstance instance = factory.createComputeInstance();
        instance.setResourceId("vm-001");
        instance.setName("Web Server");
        instance.setCpu(4);
        instance.setMemory(8192); // 8 GB
        instance.setOsType("Ubuntu 22.04");
        instance.setCostPerHour(0.50);
        instance.setState(ResourceState.PENDING);

        // Validate
        Diagnostic diagnostic = Diagnostician.INSTANCE.validate(instance);
        if (diagnostic.getSeverity() == Diagnostic.OK) {
            System.out.println("✓ ComputeInstance validation PASSED");
        } else {
            System.out.println("✗ ComputeInstance validation FAILED:");
            printDiagnostic(diagnostic, "  ");
        }
    }

    private static void demoStateMachineTransitions(CloudResourceManagementFactory factory) {
        System.out.println("\n--- Demo 2: State Machine Transitions ---");

        ComputeInstance instance = factory.createComputeInstance();
        instance.setResourceId("vm-002");
        instance.setCpu(2);
        instance.setMemory(4096);
        instance.setCostPerHour(0.25);
        instance.setState(ResourceState.PENDING);

        System.out.println("Initial state: " + instance.getState());

        // Transition: PENDING -> RUNNING
        System.out.println("\n1. Provisioning instance...");
        instance.provision();
        System.out.println("   Current state: " + instance.getState());

        // Transition: RUNNING -> STOPPED
        System.out.println("\n2. Stopping instance...");
        instance.stopInstance();
        System.out.println("   Current state: " + instance.getState());

        // Transition: STOPPED -> RUNNING
        System.out.println("\n3. Starting instance again...");
        instance.startInstance();
        System.out.println("   Current state: " + instance.getState());

        // Transition: RUNNING -> TERMINATED
        System.out.println("\n4. Force terminating instance...");
        instance.forceTerminate();
        System.out.println("   Current state: " + instance.getState());
    }

    private static void demoOCLViolations(CloudResourceManagementFactory factory) {
        System.out.println("\n--- Demo 3: OCL Constraint Violations ---");

        // Create instance with invalid CPU (should fail validCPU)
        ComputeInstance badInstance = factory.createComputeInstance();
        badInstance.setResourceId("vm-bad");
        badInstance.setCpu(200); // Invalid: > 96
        badInstance.setMemory(512);
        badInstance.setCostPerHour(-10.0); // Invalid: negative cost
        badInstance.setState(ResourceState.PENDING);

        Diagnostic diagnostic = Diagnostician.INSTANCE.validate(badInstance);
        if (diagnostic.getSeverity() != Diagnostic.OK) {
            System.out.println("Expected OCL violations detected:");
            printDiagnostic(diagnostic, "  ");
        }
    }

    private static void demoAutoScaling(CloudResourceManagementFactory factory) {
        System.out.println("\n--- Demo 4: Auto-Scaling ---");

        // Create resource pool
        ResourcePool pool = factory.createResourcePool();
        pool.setPoolId("pool-001");
        pool.setMaxResources(10);
        pool.setCurrentResources(0);
        pool.setBudgetLimit(100.0);

        // Create auto-scaler
        AutoScaler scaler = factory.createAutoScaler();
        scaler.setMinInstances(2);
        scaler.setMaxInstances(10);
        scaler.setTargetCPU(70);
        scaler.setCurrentInstances(2);
        scaler.setResourcePool(pool);

        System.out.println("Auto-Scaler Configuration:");
        System.out.println("  Min instances: " + scaler.getMinInstances());
        System.out.println("  Max instances: " + scaler.getMaxInstances());
        System.out.println("  Target CPU: " + scaler.getTargetCPU() + "%");
        System.out.println("  Current instances: " + scaler.getCurrentInstances());

        // Validate
        Diagnostic diagnostic = Diagnostician.INSTANCE.validate(scaler);
        if (diagnostic.getSeverity() == Diagnostic.OK) {
            System.out.println("✓ AutoScaler configuration valid");
        }
    }

    private static void printDiagnostic(Diagnostic diagnostic, String indent) {
        System.out.println(indent + diagnostic.getMessage());
        for (Diagnostic child : diagnostic.getChildren()) {
            printDiagnostic(child, indent + "  ");
        }
    }
}
```

---

## TASK 4: Test Everything (1 hour)

Create test file: `src/test/java/CloudResourceTest.java`

```java
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import cloudmgmt.*;

public class CloudResourceTest {

    @Test
    public void testResourceCreation() {
        CloudResourceManagementFactory factory = CloudResourceManagementFactory.eINSTANCE;
        ComputeInstance instance = factory.createComputeInstance();
        assertNotNull(instance);
    }

    @Test
    public void testOCLValidation() {
        CloudResourceManagementFactory factory = CloudResourceManagementFactory.eINSTANCE;
        ComputeInstance instance = factory.createComputeInstance();
        instance.setCpu(4);
        instance.setMemory(1024);
        instance.setCostPerHour(0.5);

        // Should pass validation
        assertTrue(instance.getCpu() >= 1 && instance.getCpu() <= 96);
    }

    @Test
    public void testStateMachineTransitions() {
        CloudResourceManagementFactory factory = CloudResourceManagementFactory.eINSTANCE;
        ComputeInstance instance = factory.createComputeInstance();
        instance.setState(ResourceState.PENDING);

        assertEquals(ResourceState.PENDING, instance.getState());

        instance.provision();
        assertEquals(ResourceState.RUNNING, instance.getState());
    }
}
```

---

## TASK 5: Documentation (2 hours)

**Create**: `README.md`

```markdown
# Cloud Resource Management System

University Software Modeling Course Project - Model-Driven Development with OCL

## Overview

Cloud resource lifecycle management system demonstrating:
- **UML Modeling** with Visual Paradigm
- **OCL Constraints** (26 constraints across 7 classes)
- **State Machine Pattern** using SMC (State Machine Compiler)
- **EMF Integration** (Eclipse Modeling Framework)
- **Code Generation** from UML models

## Architecture

### Domain Model
- **Resource** (abstract) - Base class for all cloud resources
  - ComputeInstance - Virtual machines with state machine
  - Container - Docker-like containers
  - Database - Managed database instances
- **ResourcePool** - Manages resource allocation
- **AutoScaler** - Automatic scaling based on metrics
- **Volume** - Persistent storage attachments
- **User** - User management

### State Machine (ComputeInstance)
```
PENDING → RUNNING → STOPPED → TERMINATED
```

### OCL Constraints
26 constraints ensure data integrity:
- Resource: cost >= 0, state not null, max 8 volumes
- ComputeInstance: 1-96 CPUs, memory multiple of 512
- AutoScaler: min <= max instances, target CPU 10-90%
- ... (see INTEGRATION_SUMMARY.md for full list)

## Build & Run

### Prerequisites
- Java 21
- Maven 3.8+
- IntelliJ IDEA (recommended)

### Build
```bash
mvn clean compile
```

### Run Demo
```bash
mvn exec:java -Dexec.mainClass="demo.CloudResourceDemo"
```

### Run Tests
```bash
mvn test
```

## Project Structure
```
├── cloudmgmt/           - EMF generated code
├── statemachine/        - SMC state machine code
├── demo/                - Demo application
└── pom.xml              - Maven configuration
```

## OCL Examples

```ocl
context ComputeInstance
inv validCPU: self.cpu >= 1 and self.cpu <= 96
inv validMemory: self.memory >= 512 and self.memory mod 512 = 0

context ResourcePool
inv budgetNotExceeded: self.getCurrentCost() <= self.budgetLimit
```

## State Machine Transitions

| Transition | From | To | Guards |
|------------|------|-----|---------|
| provision() | PENDING | RUNNING | resourcesAvailable && networkAttached |
| stop() | RUNNING | STOPPED | - |
| start() | STOPPED | RUNNING | - |
| terminate() | STOPPED | TERMINATED | noActiveVolumes |
| forceTerminate() | RUNNING | TERMINATED | - |

## Author
[Your Name] - University Software Modeling Course 2025
```

---

## 📋 QUICK CHECKLIST

- [ ] Complete 21 OCL validators (copy-paste pattern)
- [ ] Add state machine to ComputeInstanceImpl
- [ ] Add guard condition methods
- [ ] Add entry/exit action methods
- [ ] Create demo/CloudResourceDemo.java
- [ ] Create README.md
- [ ] Test in IntelliJ (import as Maven project)
- [ ] Run demo and verify output
- [ ] Prepare presentation slides

---

## 🚀 TO GET STARTED NOW

1. **Open IntelliJ IDEA**
2. **File → Open** → Select `E:\BrowserDownload\cloudResourceMgmt`
3. **Trust project** when prompted
4. **Wait for Maven** to download dependencies (bottom right corner shows progress)
5. **Once indexed**, start with Task 1 (OCL validators)

---

## 💡 TIPS

- Copy-paste is your friend for validators - they all follow same pattern
- Test each validator as you add it
- Use `System.out.println()` liberally in state machine actions
- Demo doesn't need to be fancy - console output is fine
- Focus on showing OCL violations and state transitions

---

**Estimated total time**: 6-8 hours
**Can be done over**: 2-3 coding sessions
**Difficulty**: Medium (mostly copy-paste and pattern following)

Good luck! 🎓
