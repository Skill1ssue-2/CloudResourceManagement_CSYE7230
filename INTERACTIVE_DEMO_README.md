# Interactive Cloud Resource Management Demo

## Overview

This interactive demo allows you to **manually create, manage, and test** all cloud resources with real-time OCL constraint validation. You make the decisions and see the results immediately!

## Running the Interactive Demo

```bash
./mvnw exec:java -Dexec.mainClass="demo.InteractiveCloudDemo"
```

## Features

### 🎮 Interactive Menu System
- User-friendly menu-driven interface
- Step-by-step resource creation
- Real-time input validation
- Press Enter to continue workflow

### 🔧 Resource Management
1. **Create Compute Instance (VM)**
   - Choose CPU cores (1-96)
   - Configure memory (≥512 MB, divisible by 512)
   - Select OS type
   - Set cost per hour
   - OCL validation on every input!

2. **Create Container**
   - Specify Docker image
   - Configure port (1-65535)
   - Set max memory (128-8192 MB)
   - Real-time port and memory validation

3. **Create Database**
   - Choose engine (MySQL, PostgreSQL, MongoDB)
   - Configure storage (10-10000 GB)
   - Set max connections (1-1000)
   - All constraints checked immediately

4. **Create Volume**
   - Configure size (1-10240 GB)
   - Choose type (SSD or HDD)
   - Attach to resources
   - **Uniqueness validation** - prevents duplicate IDs!

5. **Manage Resource Pool**
   - Create pools with budget limits
   - Add resources to pools
   - View pool details
   - **Automatic resource counting** (OCL: resourceCountMatch)
   - **Capacity enforcement** (OCL: resourceLimit)

6. **Configure AutoScaler**
   - Set min/max instances
   - Configure target CPU (10-90%)
   - Associate with resource pool
   - **Interactive scaling simulation!**

### 🎯 State Machine Management
- Manage compute instance lifecycle
- Trigger state transitions manually:
  - provision() → RUNNING
  - stop() → STOPPED
  - start() → RUNNING
  - terminate() → TERMINATED
  - forceTerminate() → TERMINATED (from any state)
- See invalid transitions rejected in real-time!

### 📊 Resource Viewing
- View all created resources
- See resource states and costs
- Calculate total infrastructure cost
- Hourly, daily, and monthly projections

### 🧪 OCL Constraint Testing
Test what happens when constraints are violated:
1. **Invalid CPU** (outside 1-96)
2. **Invalid Memory** (not divisible by 512)
3. **Invalid Port** (outside 1-65535)
4. **Invalid Container Memory** (outside 128-8192)
5. **Invalid Database Storage** (outside 10-10000)
6. **Invalid Max Connections** (outside 1-1000)
7. **Invalid Volume Size** (outside 1-10240)
8. **Duplicate Volume ID** (uniqueness violation)
9. **Exceed Pool Capacity** (resourceLimit violation)
10. **Invalid CPU Target** (outside 10-90%)

Each test shows exactly why the constraint fails!

## Sample Interaction Flow

```
======================================================================
                CLOUD RESOURCE MANAGEMENT SYSTEM
======================================================================
Interactive Demo - Create and Manage Cloud Resources
All resources validate OCL constraints in real-time!

======================================================================
MAIN MENU
======================================================================
1. Create Compute Instance (VM)
2. Create Container
3. Create Database
4. Create Volume
5. Manage Resource Pool
6. Configure AutoScaler
7. View All Resources
8. Manage Compute Instance States
9. Test OCL Constraint Violations
0. Exit
======================================================================
Enter your choice: 1

----------------------------------------------------------------------
CREATE COMPUTE INSTANCE
----------------------------------------------------------------------

OCL Constraints:
  - CPU: Must be between 1 and 96
  - Memory: Must be >= 512 MB and divisible by 512
  - Cost Per Hour: Must be >= 0.0

Resource ID (e.g., vm-001): web-server-01
Name: Production Web Server
CPU cores (1-96): 8
Memory in MB (>= 512, divisible by 512): 16384
OS Type (e.g., Ubuntu 22.04): Ubuntu 22.04 LTS
Cost per hour: $1.25

✓ Compute Instance created successfully!
  ID: web-server-01
  Name: Production Web Server
  CPU: 8 cores
  Memory: 16384 MB
  OS: Ubuntu 22.04 LTS
  State: PENDING
  Cost: $1.25/hour

✓ All OCL constraints validated!

Press Enter to continue...
```

## Interactive Features

### ✅ Real-Time Validation
- Every input is validated immediately
- OCL constraints checked before creation
- Clear error messages with explanations
- Retry prompts for invalid inputs

### 🔄 State Machine Interaction
Choose an instance and trigger transitions:
```
Available Actions:
  1. provision() - Start provisioning
  2. start() - Start instance
  3. stop() - Stop instance
  4. terminate() - Terminate instance
  5. forceTerminate() - Force terminate

Choose action (1-6): 1

✓ State transition successful!
  ComputeInstanceFSM.PENDING → ComputeInstanceFSM.RUNNING

  OCL Constraint Check:
  ✓ runningRequiresResources: CPU=8, Memory=16384
```

### 📈 Scaling Simulation
Configure an autoscaler and simulate scaling:
```
SCALING SIMULATION
----------------------------------------------------------------------

1. Scale Up (add instances)
2. Scale Down (remove instances)

Choose action (1-2): 1
How many instances to add? 3

Scaling up...
  Current: 5
  Requested: +3
  New Count: 8

✓ Scaled to 8 instances
```

### ⚠️ Constraint Violation Testing
See what happens when you violate constraints:
```
TEST: Invalid Memory
OCL Constraint: memory >= 512 and memory mod 512 = 0
----------------------------------------------------------------------

Enter an invalid memory value (try 500 or 513): 513

❌ OCL Constraint Violation!
   Value 513 MB is not divisible by 512
   Remainder: 1
   In a production system, this would be rejected.
```

## All 21 OCL Constraints Validated

### Resource (5)
✓ validCostPerHour, stateNotNull, validResourceId, uniqueResourceId, maxVolumes

### ComputeInstance (4)
✓ validCPU, validMemory, runningRequiresResources, terminatedNoVolumes

### Container (3)
✓ validPort, validMaxMemory, validImage

### Database (3)
✓ validStorage, validConnections, engineNotNull

### ResourcePool (4)
✓ resourceLimit, nonNegativeResources, budgetPositive, resourceCountMatch

### AutoScaler (4)
✓ validBounds, maxInstanceLimit, validTargetCPU, hasResourcePool

### Volume (3)
✓ validSize, typeNotNull, uniqueVolumeId

## Why This Demo is Valuable

1. **Hands-On Learning**: Create resources yourself and see how they work
2. **Immediate Feedback**: OCL violations shown in real-time
3. **Safe Testing**: Test invalid values without breaking the system
4. **Complete Coverage**: All resource types and constraints available
5. **State Machine Practice**: Trigger transitions and see valid/invalid flows
6. **Cost Awareness**: See infrastructure costs as you build

## Tips for Using the Demo

- **Start Simple**: Create one of each resource type first
- **Test Constraints**: Use option 9 to understand OCL rules
- **Build Infrastructure**: Create a pool and add resources to it
- **Try Scaling**: Configure an autoscaler and simulate load changes
- **Manage Lifecycle**: Create a VM and walk it through all states
- **Break Things**: Intentionally violate constraints to learn boundaries

## Educational Value

This demo is perfect for:
- Understanding cloud resource management
- Learning OCL constraint validation
- Practicing state machine concepts
- Exploring model-driven development
- Testing business rule enforcement
- Building cost awareness

## Quick Start Tutorial

1. **Run the demo**: `./mvnw exec:java -Dexec.mainClass="demo.InteractiveCloudDemo"`
2. **Create a VM**: Choose option 1, follow prompts
3. **Manage its state**: Choose option 8, select your VM
4. **Create a pool**: Choose option 5, then 1
5. **Add VM to pool**: Choose option 5, then 2
6. **View everything**: Choose option 7
7. **Test violations**: Choose option 9, try different tests
8. **Exit**: Choose option 0

Enjoy exploring the Cloud Resource Management System! 🚀
