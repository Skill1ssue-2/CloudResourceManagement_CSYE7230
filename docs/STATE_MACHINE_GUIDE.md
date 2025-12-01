# Additional State Machines Guide

## 🎯 Overview

This guide explains how to create additional state machines for your Cloud Resource Management project to meet the project requirements.

---

## 📋 Current Status

✅ **Already Implemented**: ComputeInstance State Machine
- States: PENDING → RUNNING → STOPPED → TERMINATED
- Generated using SMC (State Machine Compiler)

---

## 🚀 Recommended Additional State Machines

Based on your domain model, here are the best candidates for additional state machines:

### 1. Database State Machine ⭐ (HIGHEST PRIORITY)

**Lifecycle**:
```
CREATING → AVAILABLE → BACKING_UP → AVAILABLE
                ↓
            MODIFYING → AVAILABLE
                ↓
            DELETING → DELETED
```

**Why this is important**:
- Databases have complex lifecycles
- Multiple maintenance states
- Different from compute instances
- Demonstrates understanding of different resource types

### 2. Container State Machine ⭐

**Lifecycle**:
```
PULLING_IMAGE → CREATING → RUNNING → PAUSED → RUNNING
                                ↓
                            STOPPED → RUNNING
                                ↓
                            REMOVING → REMOVED
```

**Why this is important**:
- Different from both compute and database
- Shows containerization concepts
- Includes pause/resume (unique feature)

### 3. Volume State Machine

**Lifecycle**:
```
CREATING → AVAILABLE → IN_USE → AVAILABLE
                ↓
        SNAPSHOTTING → AVAILABLE
                ↓
            DELETING → DELETED
```

---

## 🛠 How to Create State Machines in Visual Paradigm

### Option A: Using Visual Paradigm GUI (Recommended for beginners)

#### Step 1: Open Your Project
1. Open Visual Paradigm
2. Open your project: `cloudResourceMgmt.vpp`

#### Step 2: Create New State Machine Diagram
1. **Diagram** → **New** → **State Machine Diagram**
2. Name it: "Database State Machine" (or Container/Volume)

#### Step 3: Add States
1. From the **Diagram Toolbar**, select **State** icon
2. Click on canvas to create states:
   - **Initial State** (black circle)
   - **CREATING** (rounded rectangle)
   - **AVAILABLE** (rounded rectangle)
   - **BACKING_UP** (rounded rectangle)
   - **MODIFYING** (rounded rectangle)
   - **DELETING** (rounded rectangle)
   - **DELETED** (final state - double circle)

#### Step 4: Add Transitions
1. Select **Transition** icon (arrow)
2. Click from source state → target state
3. Double-click transition to add:
   - **Event name**: `create()`, `backup()`, `modify()`, etc.
   - **Guard condition**: `[canBackup]`, `[hasNoConnections]`, etc.
   - **Action**: `/ startBackup()`, `/ sendNotification()`, etc.

#### Step 5: Add State Actions
1. Double-click each state
2. In **Properties** panel, add:
   - **Entry Action**: `entry / initializeDatabase()`
   - **Do Activity**: `do / monitorConnections()`
   - **Exit Action**: `exit / cleanup()`

#### Step 6: Generate Code
1. **Tools** → **Code** → **Instant Reverse**
2. Select **Java** as language
3. Choose your state machine
4. Click **OK**

---

### Option B: Using SMC (State Machine Compiler) - Text-Based

This is what you used for ComputeInstance. Create similar `.sm` files:

#### Example: Database.sm

Create file: `Database.sm`

```smc
%class Database
%package statemachine
%fsmclass DatabaseContext
%fsmfile DatabaseContext

%start DatabaseMap::Creating
%map DatabaseMap
%%

Creating
Entry { initializeDatabase(); }
{
    provisionComplete
        [resourcesAllocated]
        Available
        { notifyAvailable(); }

    provisionFailed
        Deleted
        { cleanupResources(); }
}

Available
Entry { registerInPool(); }
{
    backup
        [canBackup]
        BackingUp
        { startBackupProcess(); }

    modify
        Modifying
        { beginMaintenance(); }

    delete
        [hasNoActiveConnections]
        Deleting
        { terminateConnections(); }

    delete
        [hasActiveConnections]
        Available
        { sendError("Cannot delete: active connections"); }
}

BackingUp
Entry { createSnapshot(); }
Do { monitorBackupProgress(); }
{
    backupComplete
        Available
        { notifyBackupComplete(); }

    backupFailed
        Available
        { logBackupFailure(); }
}

Modifying
Entry { suspendConnections(); }
{
    modificationComplete
        Available
        { resumeConnections(); }

    modificationFailed
        Available
        { rollbackChanges(); }
}

Deleting
Entry { releaseResources(); }
{
    deleteComplete
        Deleted
        { notifyDeleted(); }
}

Deleted
Entry { removeFromRegistry(); }
{
}

%%
```

#### Generate Java Code from SMC:

```bash
# Install SMC first (if not installed)
# Download from: http://smc.sourceforge.net/

# Generate Java code
smc -java Database.sm

# This creates:
# - DatabaseContext.java
# - DatabaseState.java
```

---

## 📐 State Machine Design Patterns

### Pattern 1: Simple Linear Lifecycle
```
START → STATE_A → STATE_B → END
```
**Example**: Volume (CREATING → AVAILABLE → DELETED)

### Pattern 2: Maintenance Cycle
```
START → ACTIVE → MAINTENANCE → ACTIVE → END
```
**Example**: Database (AVAILABLE → BACKING_UP → AVAILABLE)

### Pattern 3: Pause/Resume
```
START → RUNNING → PAUSED → RUNNING → END
```
**Example**: Container (RUNNING → PAUSED → RUNNING)

### Pattern 4: Error Handling
```
START → PROCESSING → [success] → SUCCESS
                   → [failure] → ERROR → END
```

---

## 🎓 For Your Project Requirements

### Minimum Requirements
The assignment requires **"State machines: simple and composite"**

#### Simple State Machine
Your **ComputeInstance** is already a simple state machine ✅

#### Composite State Machine (NEEDED!)
Create at least one composite state machine with:
- **Nested states** (substates)
- **History states** (return to previous substate)
- **Concurrent regions** (parallel states)

### Example: Database with Composite States

```
Database State Machine
├── Creating
├── Available (COMPOSITE STATE)
│   ├── Idle (substate)
│   ├── Processing (substate)
│   └── [H] (history state)
├── Maintenance (COMPOSITE STATE)
│   ├── BackingUp (substate)
│   ├── Upgrading (substate)
│   └── [H*] (deep history)
└── Deleted
```

**In Visual Paradigm**:
1. Create state **Available**
2. Right-click → **Convert to Composite State**
3. Inside Available, add substates: **Idle**, **Processing**
4. Add **History State** symbol inside Available
5. Add transitions between substates

---

## 📋 Quick Checklist for State Machines

For each state machine, include:

- [ ] At least 4-5 states
- [ ] Initial state (black dot)
- [ ] Final state (double circle) - if applicable
- [ ] 5-8 transitions with:
  - [ ] Event triggers
  - [ ] Guard conditions (at least 2)
  - [ ] Actions
- [ ] State actions:
  - [ ] Entry actions (at least 2 states)
  - [ ] Exit actions (at least 1 state)
  - [ ] Do activities (at least 1 state)
- [ ] At least ONE composite state (nested states)
- [ ] Export diagram as image (.png or .jpg)
- [ ] Generate code (if using SMC)

---

## 🎯 Recommended Strategy for Your Project

### Minimal Effort (3-4 hours)
1. **Database State Machine** (simple)
   - 5 states: Creating, Available, BackingUp, Deleting, Deleted
   - Make "Available" a composite state with 2 substates
   - Use Visual Paradigm GUI
   - Export diagram as PNG

2. **Container State Machine** (simple)
   - 5 states: Pulling, Creating, Running, Stopped, Removed
   - Add pause/resume transitions
   - Use Visual Paradigm GUI
   - Export diagram as PNG

### Moderate Effort (6-8 hours)
Add SMC code generation:
1. Create `.sm` files for Database and Container
2. Generate Java code using SMC
3. Integrate into your demo application
4. Show state transitions in action

### Maximum Impact (for presentation)
1. Create all three state machines (Database, Container, Volume)
2. Make Database composite with history states
3. Generate code and integrate
4. Create demo showing all state machines
5. Compare with ComputeInstance in presentation

---

## 🖼 State Machine Diagram Example

For Database with composite states:

```
┌─────────────────────────────────────────────────────────┐
│                  Database State Machine                  │
└─────────────────────────────────────────────────────────┘

    ●  (initial)
    │
    │ create()
    ↓
┌──────────────┐
│  Creating    │ entry / initializeDatabase()
└──────────────┘
    │
    │ provisionComplete [resourcesAllocated]
    ↓
┌────────────────────────────────────────────────────┐
│  Available (Composite State)                       │
│  ┌──────────────┐        ┌──────────────┐         │
│  │   Idle       │───────→│ Processing   │         │
│  │              │  query │              │         │
│  └──────────────┘←───────└──────────────┘         │
│         ↑  (H)     completed                      │
│         │                                          │
└─────────┼──────────────────────────────────────────┘
          │ backup()
          ↓
┌──────────────┐
│ BackingUp    │ entry / createSnapshot()
│              │ do / monitorProgress()
└──────────────┘
    │
    │ backupComplete
    ↓
   (back to Available:History)
```

---

## 💻 Visual Paradigm Tips

### Tip 1: Aligning States
- Select multiple states
- **Format** → **Align** → **Align Left/Right/Center**

### Tip 2: Styling
- Right-click state → **Presentation Options**
- Change colors, fonts, borders
- Use consistent colors (e.g., green for active, red for error, gray for inactive)

### Tip 3: Exporting Diagrams
- **Diagram** → **Export Diagram**
- Choose **PNG** format
- Resolution: 300 DPI (high quality)
- Save as: `database_state_machine.png`

### Tip 4: Documentation
- Add notes to explain complex transitions
- Use **Note** symbol from toolbar
- Link notes to specific states/transitions

---

## 📊 For Your Project Report

Include for each state machine:

1. **Diagram** (high-quality image)
2. **State Table**:

| State | Entry Action | Do Activity | Exit Action |
|-------|-------------|-------------|-------------|
| Creating | initializeDatabase() | - | - |
| Available | registerInPool() | monitorConnections() | unregister() |
| BackingUp | createSnapshot() | monitorProgress() | verifyBackup() |
| ... | ... | ... | ... |

3. **Transition Table**:

| From | Event | Guard | To | Action |
|------|-------|-------|----|----|
| Creating | provisionComplete | resourcesAllocated | Available | notifyAvailable() |
| Available | backup | canBackup | BackingUp | startBackup() |
| ... | ... | ... | ... | ... |

4. **Critical Evaluation**:
   - Why this state machine is needed
   - How it differs from ComputeInstance
   - Challenges in design
   - Alternatives considered

---

## 🚀 Next Steps

1. **Choose your state machines** (Database + Container recommended)
2. **Design on paper first** (sketch states and transitions)
3. **Create in Visual Paradigm**
4. **Export diagrams**
5. **Optionally generate code with SMC**
6. **Document in your report**

---

## 📝 Common Mistakes to Avoid

❌ **Too simple** - Just 3 states with no complexity
❌ **No composite states** - Requirements ask for them!
❌ **No guard conditions** - Show conditional logic
❌ **No actions** - Entry/exit/do activities demonstrate understanding
❌ **Inconsistent with domain** - States must make sense for that resource
❌ **No final state** - Some lifecycles should end (e.g., DELETED)

✅ **Good state machine**:
- 5+ states
- At least one composite state
- Multiple guard conditions
- Entry/exit/do actions
- Makes sense for the domain
- Well-documented

---

Good luck with your state machines! 🎨
