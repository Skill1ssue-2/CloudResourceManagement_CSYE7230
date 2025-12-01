# Use Case Diagram - Cloud Resource Management System

## Actor-Based Layout (Recommended for Presentation)

```mermaid
flowchart TB
    subgraph Actors
        User["👤 User<br/>(Cloud Administrator)"]
        AutoScaler["⚙️ AutoScaler<br/>(System)"]
    end

    subgraph System["Cloud Resource Management System"]
        direction TB

        subgraph VM["Virtual Machine Management"]
            UC1["Create ComputeInstance"]
            UC2["Provision VM<br/>(with guard conditions)"]
            UC3["Start/Stop VM"]
            UC4["Terminate VM"]
        end

        subgraph Storage["Storage Management"]
            UC5["Create Volume"]
            UC6["Attach/Detach Volume"]
            UC7["Snapshot Volume"]
        end

        subgraph Container["Container Operations"]
            UC8["Create Container"]
            UC9["Pause/Resume Container"]
            UC10["Remove Container"]
        end

        subgraph Database["Database Operations"]
            UC11["Create Database"]
            UC12["Backup Database"]
            UC13["Query Database"]
        end

        subgraph Scaling["Auto-Scaling & Monitoring"]
            UC14["Configure AutoScaler"]
            UC15["Monitor Resource Pool"]
            UC16["Auto-scale Resources"]
        end

        subgraph Billing["Cost Management"]
            UC17["Calculate Resource Costs"]
        end
    end

    %% User interactions
    User --> UC1
    User --> UC2
    User --> UC3
    User --> UC4
    User --> UC5
    User --> UC6
    User --> UC7
    User --> UC8
    User --> UC9
    User --> UC10
    User --> UC11
    User --> UC12
    User --> UC14
    User --> UC15
    User --> UC17

    %% AutoScaler interactions
    AutoScaler --> UC16
    AutoScaler -.monitors.-> UC15

    %% Relationships
    UC2 -.includes.-> UC1
    UC16 -.triggers.-> UC2
    UC7 -.extends.-> UC6

    style User fill:#e1f5ff
    style AutoScaler fill:#fff4e1
    style VM fill:#d4edda
    style Storage fill:#d1ecf1
    style Container fill:#f8d7da
    style Database fill:#e2d9f3
    style Scaling fill:#fff3cd
    style Billing fill:#f5c6cb
```

## Simplified Actor-Based Layout

```mermaid
graph LR
    User((User))
    System((AutoScaler))

    subgraph CloudSystem["Cloud Resource Management System"]
        direction TB

        CreateVM["Create & Provision<br/>Virtual Machines"]
        ManageStorage["Manage Storage<br/>Volumes"]
        RunContainers["Run & Manage<br/>Containers"]
        OperateDB["Operate<br/>Databases"]
        AutoScale["Auto-scale<br/>Resources"]
        MonitorBill["Monitor &<br/>Calculate Costs"]
    end

    User --> CreateVM
    User --> ManageStorage
    User --> RunContainers
    User --> OperateDB
    User --> MonitorBill

    System --> AutoScale
    AutoScale -.triggers.-> CreateVM

    style User fill:#4a90e2,stroke:#333,color:#fff
    style System fill:#f39c12,stroke:#333,color:#fff
```

## Original Mermaid Diagram

```mermaid
graph TB
    subgraph "Cloud Resource Management System"
        UC1[Create Resource]
        UC2[Provision ComputeInstance]
        UC3[Attach Volume]
        UC4[Detach Volume]
        UC5[Start Instance]
        UC6[Stop Instance]
        UC7[Terminate Instance]
        UC8[Create Container]
        UC9[Pause/Resume Container]
        UC10[Create Database]
        UC11[Backup Database]
        UC12[Scale Resources]
        UC13[Monitor Resources]
        UC14[Calculate Costs]
        UC15[Manage Resource Pool]
        UC16[Configure AutoScaler]
    end

    User((User))
    System((System/AutoScaler))

    User --> UC1
    User --> UC2
    User --> UC3
    User --> UC4
    User --> UC5
    User --> UC6
    User --> UC7
    User --> UC8
    User --> UC9
    User --> UC10
    User --> UC11
    User --> UC13
    User --> UC14
    User --> UC15
    User --> UC16

    System --> UC12
    System --> UC13

    UC2 -.includes.-> UC1
    UC8 -.includes.-> UC1
    UC10 -.includes.-> UC1
    UC2 -.includes.-> UC14
    UC12 -.includes.-> UC2
```

## Alternative: Actor-Based Layout

```mermaid
%%{init: {'theme':'base'}}%%
flowchart LR
    User((User<br/>Administrator))
    AutoScaler((AutoScaler<br/>System))

    subgraph ResourceManagement["Resource Management"]
        direction TB
        CreateResource["Create Resource"]
        ProvisionVM["Provision VM"]
        ManageLifecycle["Manage Lifecycle<br/>Start/Stop/Terminate"]
        AttachStorage["Attach/Detach<br/>Volumes"]
    end

    subgraph ContainerOps["Container Operations"]
        direction TB
        CreateContainer["Create Container"]
        PauseResume["Pause/Resume<br/>Container"]
    end

    subgraph DatabaseOps["Database Operations"]
        direction TB
        CreateDB["Create Database"]
        BackupDB["Backup Database"]
        QueryDB["Process Queries"]
    end

    subgraph PoolManagement["Pool & Scaling"]
        direction TB
        ManagePool["Manage Resource Pool"]
        ConfigScale["Configure AutoScaler"]
        AutoScale["Auto-scale Instances"]
    end

    subgraph Monitoring["Monitoring & Billing"]
        direction TB
        MonitorRes["Monitor Resources"]
        CalcCost["Calculate Costs"]
    end

    User --> ResourceManagement
    User --> ContainerOps
    User --> DatabaseOps
    User --> PoolManagement
    User --> Monitoring

    AutoScaler --> AutoScale
    AutoScale --> ProvisionVM
```

## Simple Use Case Diagram (PlantUML-style in Mermaid)

```mermaid
graph TB
    User[/"👤 User"/]
    Admin[/"👤 Administrator"/]
    System[/"⚙️ AutoScaler System"/]

    subgraph System_Boundary["Cloud Resource Management System"]
        direction TB

        subgraph Core["Core Resource Management"]
            UC1(Create Resource)
            UC2(Provision ComputeInstance)
            UC3(Terminate Resource)
        end

        subgraph Storage["Storage Management"]
            UC4(Attach Volume)
            UC5(Detach Volume)
            UC6(Snapshot Volume)
        end

        subgraph Container["Container Management"]
            UC7(Create Container)
            UC8(Pause/Resume Container)
            UC9(Remove Container)
        end

        subgraph Database["Database Management"]
            UC10(Create Database)
            UC11(Backup Database)
            UC12(Query Database)
        end

        subgraph Scaling["Auto-Scaling"]
            UC13(Configure AutoScaler)
            UC14(Auto-scale Resources)
            UC15(Monitor Pool)
        end

        subgraph Billing["Monitoring & Billing"]
            UC16(Monitor Resources)
            UC17(Calculate Costs)
        end
    end

    User --> UC1
    User --> UC2
    User --> UC3
    User --> UC4
    User --> UC5
    User --> UC7
    User --> UC8
    User --> UC10
    User --> UC16
    User --> UC17

    Admin --> UC13
    Admin --> UC15

    System --> UC14
    System --> UC15

    UC2 -.->|includes| UC1
    UC7 -.->|includes| UC1
    UC10 -.->|includes| UC1
    UC14 -.->|includes| UC2
    UC6 -.->|extends| UC4
```

## Use Case Descriptions

### Primary Actors
- **User**: Creates and manages cloud resources (VMs, containers, databases)
- **Administrator**: Configures resource pools and scaling policies
- **AutoScaler System**: Automatically scales resources based on demand

### Key Use Cases

#### Resource Management
1. **Create Resource** - User creates new cloud resource (VM/Container/Database)
2. **Provision ComputeInstance** - User provisions a VM with CPU/memory
3. **Manage Lifecycle** - Start, stop, or terminate resources
4. **Attach/Detach Volume** - User manages storage attachments

#### Container Operations
5. **Create Container** - User creates containerized application
6. **Pause/Resume Container** - User temporarily freezes container state
7. **Remove Container** - User removes container and cleans up

#### Database Operations
8. **Create Database** - User creates database instance
9. **Backup Database** - User initiates database backup
10. **Process Queries** - Database handles query requests

#### Auto-Scaling
11. **Configure AutoScaler** - Admin sets min/max instances and target CPU
12. **Auto-scale Resources** - System automatically provisions/terminates instances
13. **Monitor Pool** - System monitors resource pool status

#### Monitoring & Billing
14. **Monitor Resources** - User views resource status and metrics
15. **Calculate Costs** - System calculates resource costs based on usage

### Relationships
- **Includes**: Provision ComputeInstance includes Create Resource
- **Includes**: Auto-scale includes Provision ComputeInstance
- **Extends**: Snapshot Volume extends Attach Volume
