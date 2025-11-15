package demo;

import cloudmgmt.*;
import cloudmgmt.impl.*;
import cloudmgmt.util.CloudResourceManagementValidator;

import org.eclipse.emf.common.util.BasicDiagnostic;
import org.eclipse.emf.common.util.Diagnostic;

import java.util.HashMap;
import java.util.Map;

/**
 * Cloud Resource Management System - Demo Application
 *
 * This demo showcases:
 * 1. OCL Constraint Validation (26 constraints across 7 classes)
 * 2. State Machine Pattern (PENDING -> RUNNING -> STOPPED -> TERMINATED)
 * 3. Auto-scaling Logic
 * 4. Resource Management (Volumes, Pools, etc.)
 *
 * @author Cloud Resource Management Team
 * @version 1.0
 */
public class CloudResourceDemo {

    private static final CloudResourceManagementFactory factory = CloudResourceManagementFactory.eINSTANCE;
    private static final CloudResourceManagementValidator validator = CloudResourceManagementValidator.INSTANCE;
    private static int testNumber = 0;

    public static void main(String[] args) {
        System.out.println("=".repeat(80));
        System.out.println("CLOUD RESOURCE MANAGEMENT SYSTEM - DEMONSTRATION");
        System.out.println("University Software Modeling Course - Model-Driven Development");
        System.out.println("=".repeat(80));
        System.out.println();

        // Part 1: OCL Validation Demonstrations
        demonstrateOCLValidation();

        System.out.println();
        System.out.println("=".repeat(80));

        // Part 2: State Machine Demonstrations
        demonstrateStateMachine();

        System.out.println();
        System.out.println("=".repeat(80));

        // Part 3: Auto-Scaling Demonstration
        demonstrateAutoScaling();

        System.out.println();
        System.out.println("=".repeat(80));

        // Part 4: Complex Scenario - Full Lifecycle
        demonstrateComplexScenario();

        System.out.println();
        System.out.println("=".repeat(80));
        System.out.println("DEMO COMPLETE");
        System.out.println("=".repeat(80));
    }

    /**
     * Part 1: Demonstrate OCL Constraint Validation
     * Shows both valid and invalid scenarios for each resource type
     */
    private static void demonstrateOCLValidation() {
        printSectionHeader("PART 1: OCL CONSTRAINT VALIDATION");

        // Test 1: ComputeInstance - Valid Configuration
        printTestHeader("Valid ComputeInstance (all constraints satisfied)");
        ComputeInstance validInstance = factory.createComputeInstance();
        validInstance.setResourceId("vm-001");
        validInstance.setCpu(4);
        validInstance.setMemory(2048); // 2048 MB = multiple of 512
        validInstance.setOsType("Ubuntu 22.04");
        validInstance.setCostPerHour(0.50);
        validInstance.setState(ResourceState.PENDING);
        validateAndReport(validInstance);

        // Test 2: ComputeInstance - Invalid CPU (out of range)
        printTestHeader("Invalid ComputeInstance (CPU out of range 1-96)");
        ComputeInstance invalidCPU = factory.createComputeInstance();
        invalidCPU.setResourceId("vm-002");
        invalidCPU.setCpu(128); // Invalid: > 96
        invalidCPU.setMemory(1024);
        invalidCPU.setOsType("Windows Server");
        invalidCPU.setCostPerHour(1.00);
        invalidCPU.setState(ResourceState.PENDING);
        validateAndReport(invalidCPU);

        // Test 3: ComputeInstance - Invalid Memory (not multiple of 512)
        printTestHeader("Invalid ComputeInstance (memory not multiple of 512)");
        ComputeInstance invalidMemory = factory.createComputeInstance();
        invalidMemory.setResourceId("vm-003");
        invalidMemory.setCpu(2);
        invalidMemory.setMemory(1000); // Invalid: not multiple of 512
        invalidMemory.setOsType("CentOS 8");
        invalidMemory.setCostPerHour(0.30);
        invalidMemory.setState(ResourceState.PENDING);
        validateAndReport(invalidMemory);

        // Test 4: Container - Valid Configuration
        printTestHeader("Valid Container (all constraints satisfied)");
        Container validContainer = factory.createContainer();
        validContainer.setResourceId("container-001");
        validContainer.setPort(8080);
        validContainer.setMaxMemory(512); // Valid: 128-8192 MB
        validContainer.setImage("nginx:latest");
        validContainer.setCostPerHour(0.10);
        validContainer.setState(ResourceState.PENDING);
        validateAndReport(validContainer);

        // Test 5: Container - Invalid Port
        printTestHeader("Invalid Container (port out of range 1-65535)");
        Container invalidPort = factory.createContainer();
        invalidPort.setResourceId("container-002");
        invalidPort.setPort(70000); // Invalid: > 65535
        invalidPort.setMaxMemory(256);
        invalidPort.setImage("redis:alpine");
        invalidPort.setCostPerHour(0.08);
        invalidPort.setState(ResourceState.PENDING);
        validateAndReport(invalidPort);

        // Test 6: Database - Valid Configuration
        printTestHeader("Valid Database (all constraints satisfied)");
        Database validDB = factory.createDatabase();
        validDB.setResourceId("db-001");
        validDB.setStorageGB(100); // Valid: 10-10000 GB
        validDB.setMaxConnections(50); // Valid: 1-1000
        validDB.setEngine(DatabaseEngine.POSTGRESQL);
        validDB.setCostPerHour(0.80);
        validDB.setState(ResourceState.PENDING);
        validateAndReport(validDB);

        // Test 7: Database - Invalid Storage
        printTestHeader("Invalid Database (storage out of range 10-10000 GB)");
        Database invalidStorage = factory.createDatabase();
        invalidStorage.setResourceId("db-002");
        invalidStorage.setStorageGB(15000); // Invalid: > 10000
        invalidStorage.setMaxConnections(100);
        invalidStorage.setEngine(DatabaseEngine.MYSQL);
        invalidStorage.setCostPerHour(1.20);
        invalidStorage.setState(ResourceState.PENDING);
        validateAndReport(invalidStorage);

        // Test 8: Volume - Valid Configuration
        printTestHeader("Valid Volume (all constraints satisfied)");
        Volume validVolume = factory.createVolume();
        validVolume.setVolumeId("vol-001");
        validVolume.setSize(50); // Valid: 1-10240 GB
        validVolume.setType(VolumeType.SSD);
        validateAndReport(validVolume);

        // Test 9: Volume - Invalid Size
        printTestHeader("Invalid Volume (size out of range 1-10240 GB)");
        Volume invalidVolume = factory.createVolume();
        invalidVolume.setVolumeId("vol-002");
        invalidVolume.setSize(20000); // Invalid: > 10240
        invalidVolume.setType(VolumeType.HDD);
        validateAndReport(invalidVolume);

        // Test 10: Resource - Invalid Cost Per Hour
        printTestHeader("Invalid Resource (negative cost per hour)");
        ComputeInstance negativeCost = factory.createComputeInstance();
        negativeCost.setResourceId("vm-004");
        negativeCost.setCpu(2);
        negativeCost.setMemory(1024);
        negativeCost.setOsType("Debian");
        negativeCost.setCostPerHour(-0.50); // Invalid: negative cost
        negativeCost.setState(ResourceState.PENDING);
        validateAndReport(negativeCost);

        // Test 11: Resource - Too Many Volumes (max 8)
        printTestHeader("Invalid Resource (more than 8 volumes attached)");
        ComputeInstance tooManyVolumes = factory.createComputeInstance();
        tooManyVolumes.setResourceId("vm-005");
        tooManyVolumes.setCpu(8);
        tooManyVolumes.setMemory(4096);
        tooManyVolumes.setOsType("RHEL 8");
        tooManyVolumes.setCostPerHour(1.50);
        tooManyVolumes.setState(ResourceState.PENDING);
        // Attach 9 volumes (exceeds limit of 8)
        for (int i = 1; i <= 9; i++) {
            Volume vol = factory.createVolume();
            vol.setVolumeId("vol-extra-" + i);
            vol.setSize(10);
            vol.setType(VolumeType.SSD);
            tooManyVolumes.getVolumes().add(vol);
        }
        validateAndReport(tooManyVolumes);

        // Test 12: ResourcePool - Valid Configuration
        printTestHeader("Valid ResourcePool (all constraints satisfied)");
        ResourcePool validPool = factory.createResourcePool();
        validPool.setPoolId("pool-001");
        validPool.setRegion("us-east-1");
        validPool.setMaxResources(10);
        validPool.setCurrentResources(5); // Valid: <= maxResources
        validPool.setBudgetLimit(1000.0); // Valid: > 0
        validateAndReport(validPool);

        // Test 13: ResourcePool - Exceeds Capacity
        printTestHeader("Invalid ResourcePool (current > max resources)");
        ResourcePool overCapacity = factory.createResourcePool();
        overCapacity.setPoolId("pool-002");
        overCapacity.setRegion("eu-west-1");
        overCapacity.setMaxResources(10);
        overCapacity.setCurrentResources(15); // Invalid: > maxResources
        overCapacity.setBudgetLimit(500.0);
        validateAndReport(overCapacity);

        // Test 14: AutoScaler - Valid Configuration
        printTestHeader("Valid AutoScaler (all constraints satisfied)");
        AutoScaler validScaler = factory.createAutoScaler();
        validScaler.setMinInstances(2); // Valid: >= 1
        validScaler.setMaxInstances(10); // Valid: <= 100 and >= minInstances
        validScaler.setTargetCPU(70); // Valid: 10-90
        ResourcePool pool = factory.createResourcePool();
        pool.setPoolId("pool-scaler");
        pool.setRegion("ap-south-1");
        pool.setMaxResources(20);
        pool.setCurrentResources(0);
        pool.setBudgetLimit(2000.0);
        validScaler.setResourcePool(pool);
        validateAndReport(validScaler);

        // Test 15: AutoScaler - Invalid Bounds
        printTestHeader("Invalid AutoScaler (min > max instances)");
        AutoScaler invalidBounds = factory.createAutoScaler();
        invalidBounds.setMinInstances(15); // Invalid: > maxInstances
        invalidBounds.setMaxInstances(10);
        invalidBounds.setTargetCPU(60);
        invalidBounds.setResourcePool(pool);
        validateAndReport(invalidBounds);

        // Test 16: AutoScaler - Invalid Target CPU
        printTestHeader("Invalid AutoScaler (targetCPU out of range 10-90)");
        AutoScaler invalidCPU = factory.createAutoScaler();
        invalidCPU.setMinInstances(1);
        invalidCPU.setMaxInstances(5);
        invalidCPU.setTargetCPU(95); // Invalid: > 90
        invalidCPU.setResourcePool(pool);
        validateAndReport(invalidCPU);
    }

    /**
     * Part 2: Demonstrate State Machine Pattern
     * Shows lifecycle transitions: PENDING -> RUNNING -> STOPPED -> TERMINATED
     */
    private static void demonstrateStateMachine() {
        printSectionHeader("PART 2: STATE MACHINE PATTERN DEMONSTRATION");

        printTestHeader("Complete Instance Lifecycle (PENDING -> RUNNING -> STOPPED -> TERMINATED)");

        // Create a compute instance
        ComputeInstanceImpl instance = (ComputeInstanceImpl) factory.createComputeInstance();
        instance.setResourceId("vm-lifecycle-001");
        instance.setCpu(4);
        instance.setMemory(2048);
        instance.setOsType("Ubuntu 22.04 LTS");
        instance.setCostPerHour(0.45);
        instance.setState(ResourceState.PENDING);

        System.out.println("Initial State: " + instance.getCurrentStateName());
        System.out.println();

        // Transition 1: PENDING -> RUNNING (provision)
        System.out.println("ACTION: Provisioning instance (PENDING -> RUNNING)...");
        try {
            instance.provision();
            System.out.println("  Current State: " + instance.getCurrentStateName());
            System.out.println("  Resource State: " + instance.getState());
        } catch (Exception e) {
            System.out.println("  Error: " + e.getMessage());
        }
        System.out.println();

        // Collect metrics while running
        System.out.println("ACTION: Collecting metrics from running instance...");
        instance.collectMetrics();
        System.out.println();

        // Transition 2: RUNNING -> STOPPED (stop)
        System.out.println("ACTION: Stopping instance (RUNNING -> STOPPED)...");
        try {
            instance.stop();
            System.out.println("  Current State: " + instance.getCurrentStateName());
            System.out.println("  Resource State: " + instance.getState());
        } catch (Exception e) {
            System.out.println("  Error: " + e.getMessage());
        }
        System.out.println();

        // Release compute resources while stopped
        System.out.println("ACTION: Releasing compute resources...");
        instance.releaseComputeResources();
        System.out.println();

        // Transition 3: STOPPED -> RUNNING (restart)
        System.out.println("ACTION: Restarting instance (STOPPED -> RUNNING)...");
        try {
            instance.start();
            System.out.println("  Current State: " + instance.getCurrentStateName());
            System.out.println("  Resource State: " + instance.getState());
        } catch (Exception e) {
            System.out.println("  Error: " + e.getMessage());
        }
        System.out.println();

        // Transition 4: RUNNING -> STOPPED (stop again)
        System.out.println("ACTION: Stopping instance again (RUNNING -> STOPPED)...");
        try {
            instance.stop();
            System.out.println("  Current State: " + instance.getCurrentStateName());
        } catch (Exception e) {
            System.out.println("  Error: " + e.getMessage());
        }
        System.out.println();

        // Transition 5: STOPPED -> TERMINATED (terminate)
        System.out.println("ACTION: Terminating instance (STOPPED -> TERMINATED)...");
        try {
            instance.terminate();
            System.out.println("  Current State: " + instance.getCurrentStateName());
            System.out.println("  Resource State: " + instance.getState());
        } catch (Exception e) {
            System.out.println("  Error: " + e.getMessage());
        }
        System.out.println();

        // Demonstrate force terminate from RUNNING state
        printTestHeader("Force Terminate (RUNNING -> TERMINATED directly)");

        ComputeInstanceImpl instance2 = (ComputeInstanceImpl) factory.createComputeInstance();
        instance2.setResourceId("vm-force-001");
        instance2.setCpu(2);
        instance2.setMemory(1024);
        instance2.setOsType("Alpine Linux");
        instance2.setCostPerHour(0.20);
        instance2.setState(ResourceState.PENDING);

        System.out.println("Initial State: " + instance2.getCurrentStateName());
        System.out.println();

        System.out.println("ACTION: Provisioning...");
        instance2.provision();
        System.out.println("  Current State: " + instance2.getCurrentStateName());
        System.out.println();

        System.out.println("ACTION: Force terminating from RUNNING state...");
        try {
            instance2.forceTerminate();
            System.out.println("  Current State: " + instance2.getCurrentStateName());
            System.out.println("  Resource State: " + instance2.getState());
        } catch (Exception e) {
            System.out.println("  Error: " + e.getMessage());
        }
        System.out.println();
    }

    /**
     * Part 3: Demonstrate Auto-Scaling Logic
     * Shows how AutoScaler manages instance scaling based on CPU targets
     */
    private static void demonstrateAutoScaling() {
        printSectionHeader("PART 3: AUTO-SCALING DEMONSTRATION");

        printTestHeader("Auto-Scaler Configuration and Simulation");

        // Create resource pool
        ResourcePool pool = factory.createResourcePool();
        pool.setPoolId("pool-autoscale");
        pool.setRegion("us-west-2");
        pool.setMaxResources(50);
        pool.setCurrentResources(0);
        pool.setBudgetLimit(5000.0);

        // Create auto-scaler
        AutoScaler scaler = factory.createAutoScaler();
        scaler.setMinInstances(2);
        scaler.setMaxInstances(20);
        scaler.setTargetCPU(75);
        scaler.setResourcePool(pool);

        System.out.println("Auto-Scaler Configuration:");
        System.out.println("  Min Instances: " + scaler.getMinInstances());
        System.out.println("  Max Instances: " + scaler.getMaxInstances());
        System.out.println("  Target CPU: " + scaler.getTargetCPU() + "%");
        System.out.println("  Resource Pool: " + pool.getPoolId() + " (" + pool.getRegion() + ")");
        System.out.println("  Pool Capacity: " + pool.getMaxResources() + " resources");
        System.out.println("  Budget: $" + pool.getBudgetLimit());
        System.out.println();

        // Validate auto-scaler
        validateAndReport(scaler);
        System.out.println();

        // Simulate scaling scenario
        System.out.println("SIMULATION: Load increases, CPU at 90%");
        System.out.println("  -> Auto-scaler would scale UP (current CPU 90% > target 75%)");
        System.out.println("  -> Action: Add instances until CPU drops to ~75%");
        System.out.println();

        System.out.println("SIMULATION: Load decreases, CPU at 50%");
        System.out.println("  -> Auto-scaler would scale DOWN (current CPU 50% < target 75%)");
        System.out.println("  -> Action: Remove instances (min: " + scaler.getMinInstances() + ") until CPU rises to ~75%");
        System.out.println();

        // Add instances to pool
        System.out.println("Adding instances to pool...");
        for (int i = 1; i <= 5; i++) {
            ComputeInstance inst = factory.createComputeInstance();
            inst.setResourceId("vm-scaled-" + String.format("%03d", i));
            inst.setCpu(2);
            inst.setMemory(1024);
            inst.setOsType("Amazon Linux 2");
            inst.setCostPerHour(0.25);
            inst.setState(ResourceState.RUNNING);
            pool.getResources().add(inst);
            pool.setCurrentResources(pool.getCurrentResources() + 1);
        }

        System.out.println("  Pool now has " + pool.getCurrentResources() + " instances");
        System.out.println("  Total cost: $" + (pool.getCurrentResources() * 0.25) + "/hour");
        System.out.println();

        // Validate pool
        validateAndReport(pool);
    }

    /**
     * Part 4: Complex Scenario - Full System Integration
     * Demonstrates complete workflow with multiple resource types
     */
    private static void demonstrateComplexScenario() {
        printSectionHeader("PART 4: COMPLEX SCENARIO - COMPLETE WORKFLOW");

        printTestHeader("Multi-Tier Application Deployment");

        // Create resource pool
        ResourcePool pool = factory.createResourcePool();
        pool.setPoolId("pool-prod-001");
        pool.setRegion("us-east-1");
        pool.setMaxResources(100);
        pool.setCurrentResources(0);
        pool.setBudgetLimit(10000.0);

        System.out.println("STEP 1: Create Resource Pool");
        System.out.println("  Pool ID: " + pool.getPoolId());
        System.out.println("  Region: " + pool.getRegion());
        System.out.println("  Capacity: " + pool.getMaxResources() + " resources");
        System.out.println("  Budget: $" + pool.getBudgetLimit());
        validateAndReport(pool);
        System.out.println();

        // Create web tier (compute instances)
        System.out.println("STEP 2: Deploy Web Tier (3 compute instances)");
        for (int i = 1; i <= 3; i++) {
            ComputeInstanceImpl webServer = (ComputeInstanceImpl) factory.createComputeInstance();
            webServer.setResourceId("web-server-" + String.format("%02d", i));
            webServer.setCpu(4);
            webServer.setMemory(4096);
            webServer.setOsType("Ubuntu 22.04 LTS");
            webServer.setCostPerHour(0.60);
            webServer.setState(ResourceState.PENDING);

            // Attach storage volume
            Volume rootVolume = factory.createVolume();
            rootVolume.setVolumeId("web-vol-" + i);
            rootVolume.setSize(50);
            rootVolume.setType(VolumeType.SSD);
            webServer.getVolumes().add(rootVolume);

            pool.getResources().add(webServer);
            pool.setCurrentResources(pool.getCurrentResources() + 1);

            System.out.println("  Created: " + webServer.getResourceId() + " (" + webServer.getCpu() + " CPU, "
                             + webServer.getMemory() + " MB, " + webServer.getVolumes().size() + " volumes)");

            // Provision instance
            webServer.provision();
        }
        System.out.println();

        // Create application tier (containers)
        System.out.println("STEP 3: Deploy Application Tier (5 containers)");
        String[] apps = {"auth-service", "user-service", "order-service", "payment-service", "notification-service"};
        int port = 8080;
        for (String app : apps) {
            Container container = factory.createContainer();
            container.setResourceId("container-" + app);
            container.setPort(port++);
            container.setMaxMemory(512);
            container.setImage(app + ":v1.2.3");
            container.setCostPerHour(0.15);
            container.setState(ResourceState.RUNNING);

            pool.getResources().add(container);
            pool.setCurrentResources(pool.getCurrentResources() + 1);

            System.out.println("  Created: " + container.getResourceId() + " (port " + container.getPort()
                             + ", image: " + container.getImage() + ")");
        }
        System.out.println();

        // Create database tier
        System.out.println("STEP 4: Deploy Database Tier (2 databases)");

        Database primaryDB = factory.createDatabase();
        primaryDB.setResourceId("db-primary");
        primaryDB.setStorageGB(500);
        primaryDB.setMaxConnections(200);
        primaryDB.setEngine(DatabaseEngine.POSTGRESQL);
        primaryDB.setCostPerHour(1.50);
        primaryDB.setState(ResourceState.RUNNING);
        pool.getResources().add(primaryDB);
        pool.setCurrentResources(pool.getCurrentResources() + 1);
        System.out.println("  Created: " + primaryDB.getResourceId() + " (" + primaryDB.getEngine()
                         + ", " + primaryDB.getStorageGB() + " GB, " + primaryDB.getMaxConnections() + " connections)");

        Database replicaDB = factory.createDatabase();
        replicaDB.setResourceId("db-replica");
        replicaDB.setStorageGB(500);
        replicaDB.setMaxConnections(100);
        replicaDB.setEngine(DatabaseEngine.POSTGRESQL);
        replicaDB.setCostPerHour(1.50);
        replicaDB.setState(ResourceState.RUNNING);
        pool.getResources().add(replicaDB);
        pool.setCurrentResources(pool.getCurrentResources() + 1);
        System.out.println("  Created: " + replicaDB.getResourceId() + " (" + replicaDB.getEngine()
                         + ", " + replicaDB.getStorageGB() + " GB, " + replicaDB.getMaxConnections() + " connections)");
        System.out.println();

        // Setup auto-scaler
        System.out.println("STEP 5: Configure Auto-Scaler for Web Tier");
        AutoScaler webScaler = factory.createAutoScaler();
        webScaler.setMinInstances(3);
        webScaler.setMaxInstances(15);
        webScaler.setTargetCPU(70);
        webScaler.setResourcePool(pool);
        System.out.println("  Auto-scaler: min=" + webScaler.getMinInstances()
                         + ", max=" + webScaler.getMaxInstances()
                         + ", target CPU=" + webScaler.getTargetCPU() + "%");
        validateAndReport(webScaler);
        System.out.println();

        // Summary
        System.out.println("DEPLOYMENT SUMMARY:");
        System.out.println("  Total Resources: " + pool.getCurrentResources() + " / " + pool.getMaxResources());
        System.out.println("  Web Servers: 3 (compute instances)");
        System.out.println("  App Services: 5 (containers)");
        System.out.println("  Databases: 2 (PostgreSQL)");

        double totalCost = (3 * 0.60) + (5 * 0.15) + (2 * 1.50);
        System.out.println("  Hourly Cost: $" + String.format("%.2f", totalCost) + " / $" + pool.getBudgetLimit() + " budget");
        System.out.println("  Monthly Estimate: $" + String.format("%.2f", totalCost * 730) + " (730 hours/month)");
        System.out.println();

        // Validate the entire pool
        System.out.println("FINAL VALIDATION:");
        validateAndReport(pool);
    }

    // ============================================================================
    // Helper Methods
    // ============================================================================

    private static void validateAndReport(Resource resource) {
        BasicDiagnostic diagnostic = new BasicDiagnostic();
        Map<Object, Object> context = new HashMap<>();

        boolean isValid = validator.validate(resource, diagnostic, context);

        System.out.println("Validation Result: " + (isValid ? "✓ VALID" : "✗ INVALID"));

        if (!isValid) {
            System.out.println("Constraint Violations:");
            for (Diagnostic child : diagnostic.getChildren()) {
                System.out.println("  - " + child.getMessage());
            }
        }
    }

    private static void validateAndReport(Volume volume) {
        BasicDiagnostic diagnostic = new BasicDiagnostic();
        Map<Object, Object> context = new HashMap<>();

        boolean isValid = validator.validate(volume, diagnostic, context);

        System.out.println("Validation Result: " + (isValid ? "✓ VALID" : "✗ INVALID"));

        if (!isValid) {
            System.out.println("Constraint Violations:");
            for (Diagnostic child : diagnostic.getChildren()) {
                System.out.println("  - " + child.getMessage());
            }
        }
    }

    private static void validateAndReport(ResourcePool pool) {
        BasicDiagnostic diagnostic = new BasicDiagnostic();
        Map<Object, Object> context = new HashMap<>();

        boolean isValid = validator.validate(pool, diagnostic, context);

        System.out.println("Validation Result: " + (isValid ? "✓ VALID" : "✗ INVALID"));

        if (!isValid) {
            System.out.println("Constraint Violations:");
            for (Diagnostic child : diagnostic.getChildren()) {
                System.out.println("  - " + child.getMessage());
            }
        }
    }

    private static void validateAndReport(AutoScaler scaler) {
        BasicDiagnostic diagnostic = new BasicDiagnostic();
        Map<Object, Object> context = new HashMap<>();

        boolean isValid = validator.validate(scaler, diagnostic, context);

        System.out.println("Validation Result: " + (isValid ? "✓ VALID" : "✗ INVALID"));

        if (!isValid) {
            System.out.println("Constraint Violations:");
            for (Diagnostic child : diagnostic.getChildren()) {
                System.out.println("  - " + child.getMessage());
            }
        }
    }

    private static void printSectionHeader(String title) {
        System.out.println("\n" + "=".repeat(80));
        System.out.println(title);
        System.out.println("=".repeat(80) + "\n");
    }

    private static void printTestHeader(String title) {
        testNumber++;
        System.out.println("-".repeat(80));
        System.out.println("Test " + testNumber + ": " + title);
        System.out.println("-".repeat(80));
    }
}
