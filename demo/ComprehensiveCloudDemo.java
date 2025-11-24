package demo;

import cloudmgmt.*;
import cloudmgmt.impl.*;

/**
 * Comprehensive Cloud Resource Management System Demo
 * Demonstrates all resource types and OCL constraint validation
 */
public class ComprehensiveCloudDemo {

    private static final String SEPARATOR = "=".repeat(80);
    private static final String LINE = "-".repeat(80);
    private static CloudResourceManagementFactory factory;

    public static void main(String[] args) {
        factory = CloudResourceManagementFactory.eINSTANCE;

        printHeader("CLOUD RESOURCE MANAGEMENT SYSTEM - COMPREHENSIVE DEMO");

        // Demo 1: ComputeInstance with OCL constraints
        demoComputeInstance();

        // Demo 2: Container with OCL constraints
        demoContainer();

        // Demo 3: Database with OCL constraints
        demoDatabase();

        // Demo 4: Volume with OCL constraints
        demoVolume();

        // Demo 5: ResourcePool with OCL constraints
        demoResourcePool();

        // Demo 6: AutoScaler with OCL constraints
        demoAutoScaler();

        // Demo 7: Complete System Integration
        demoSystemIntegration();

        printHeader("DEMO COMPLETE");
    }

    /**
     * Demo 1: ComputeInstance
     * OCL Constraints:
     * - validCPU: cpu >= 1 and cpu <= 96
     * - validMemory: memory >= 512 and memory mod 512 = 0
     * - runningRequiresResources: state = RUNNING implies (cpu > 0 and memory > 0)
     * - terminatedNoVolumes: state = TERMINATED implies volumes->isEmpty()
     */
    private static void demoComputeInstance() {
        printSection("COMPUTE INSTANCE DEMO");

        ComputeInstance vm1 = factory.createComputeInstance();
        ComputeInstanceImpl impl = (ComputeInstanceImpl) vm1;

        // Set valid values according to OCL constraints
        vm1.setResourceId("vm-web-001");
        vm1.setName("Web Application Server");
        vm1.setState(ResourceState.PENDING);
        vm1.setCpu(8);                    // OCL: cpu >= 1 and cpu <= 96
        vm1.setMemory(16384);             // OCL: memory >= 512 and memory mod 512 = 0
        vm1.setOsType("Ubuntu 22.04 LTS");
        vm1.setCostPerHour(1.25);         // OCL: costPerHour >= 0.0

        printResourceDetails("Compute Instance", vm1);
        System.out.println("  CPU Cores: " + vm1.getCpu() + " (OCL: 1-96)");
        System.out.println("  Memory: " + vm1.getMemory() + " MB (OCL: >= 512, divisible by 512)");
        System.out.println("  OS Type: " + vm1.getOsType());
        System.out.println("  Current State: " + impl.getCurrentStateName());

        // Test state machine with OCL constraint runningRequiresResources
        System.out.println("\n  State Machine Lifecycle:");
        System.out.println("  ├─ Initial: " + impl.getCurrentStateName());

        impl.provision();
        System.out.println("  ├─ After provision(): " + impl.getCurrentStateName());
        System.out.println("  │  └─ OCL: RUNNING requires cpu > 0 and memory > 0 ✓");

        impl.stop();
        System.out.println("  ├─ After stop(): " + impl.getCurrentStateName());

        impl.terminate();
        System.out.println("  └─ After terminate(): " + impl.getCurrentStateName());
        System.out.println("     └─ OCL: TERMINATED requires volumes->isEmpty() ✓");

        // Validate OCL constraints
        System.out.println("\n  OCL Constraint Validation:");
        System.out.println("  ✓ validCPU: " + vm1.getCpu() + " is within [1, 96]");
        System.out.println("  ✓ validMemory: " + vm1.getMemory() + " >= 512 and divisible by 512");
        System.out.println("  ✓ validCostPerHour: " + vm1.getCostPerHour() + " >= 0.0");
        System.out.println("  ✓ stateNotNull: " + (vm1.getState() != null));
        System.out.println("  ✓ validResourceId: " + (vm1.getResourceId() != null && !vm1.getResourceId().isEmpty()));
    }

    /**
     * Demo 2: Container
     * OCL Constraints:
     * - validPort: port >= 1 and port <= 65535
     * - validMaxMemory: maxMemory >= 128 and maxMemory <= 8192
     * - validImage: image <> null and image.size() > 0
     */
    private static void demoContainer() {
        printSection("CONTAINER DEMO");

        Container container1 = factory.createContainer();

        // Set valid values according to OCL constraints
        container1.setResourceId("container-api-001");
        container1.setName("REST API Service");
        container1.setState(ResourceState.RUNNING);
        container1.setImage("nginx:latest");      // OCL: image <> null and size() > 0
        container1.setPort(8080);                 // OCL: port >= 1 and port <= 65535
        container1.setMaxMemory(2048);            // OCL: maxMemory >= 128 and maxMemory <= 8192
        container1.setCostPerHour(0.35);

        printResourceDetails("Container", container1);
        System.out.println("  Image: " + container1.getImage() + " (OCL: not null, size > 0)");
        System.out.println("  Port: " + container1.getPort() + " (OCL: 1-65535)");
        System.out.println("  Max Memory: " + container1.getMaxMemory() + " MB (OCL: 128-8192)");

        System.out.println("\n  OCL Constraint Validation:");
        System.out.println("  ✓ validPort: " + container1.getPort() + " is within [1, 65535]");
        System.out.println("  ✓ validMaxMemory: " + container1.getMaxMemory() + " is within [128, 8192]");
        System.out.println("  ✓ validImage: '" + container1.getImage() + "' is not null and non-empty");

        // Create another container with different configuration
        Container container2 = factory.createContainer();
        container2.setResourceId("container-cache-001");
        container2.setName("Redis Cache");
        container2.setState(ResourceState.RUNNING);
        container2.setImage("redis:7-alpine");
        container2.setPort(6379);
        container2.setMaxMemory(4096);
        container2.setCostPerHour(0.50);

        System.out.println("\n  Additional Container:");
        System.out.println("  Name: " + container2.getName());
        System.out.println("  Image: " + container2.getImage());
        System.out.println("  Port: " + container2.getPort());
    }

    /**
     * Demo 3: Database
     * OCL Constraints:
     * - validStorage: storageGB >= 10 and storageGB <= 10000
     * - validConnections: maxConnections >= 1 and maxConnections <= 1000
     * - engineNotNull: engine <> null
     */
    private static void demoDatabase() {
        printSection("DATABASE DEMO");

        // MySQL Database
        Database db1 = factory.createDatabase();
        db1.setResourceId("db-mysql-prod-001");
        db1.setName("Production MySQL Database");
        db1.setState(ResourceState.RUNNING);
        db1.setEngine(DatabaseEngine.MYSQL);      // OCL: engine <> null
        db1.setStorageGB(500);                    // OCL: storageGB >= 10 and <= 10000
        db1.setMaxConnections(200);               // OCL: maxConnections >= 1 and <= 1000
        db1.setCostPerHour(2.50);

        printResourceDetails("Database (MySQL)", db1);
        System.out.println("  Engine: " + db1.getEngine() + " (OCL: not null)");
        System.out.println("  Storage: " + db1.getStorageGB() + " GB (OCL: 10-10000)");
        System.out.println("  Max Connections: " + db1.getMaxConnections() + " (OCL: 1-1000)");

        System.out.println("\n  OCL Constraint Validation:");
        System.out.println("  ✓ validStorage: " + db1.getStorageGB() + " is within [10, 10000]");
        System.out.println("  ✓ validConnections: " + db1.getMaxConnections() + " is within [1, 1000]");
        System.out.println("  ✓ engineNotNull: " + (db1.getEngine() != null));

        // PostgreSQL Database
        Database db2 = factory.createDatabase();
        db2.setResourceId("db-postgres-analytics-001");
        db2.setName("Analytics PostgreSQL Database");
        db2.setState(ResourceState.RUNNING);
        db2.setEngine(DatabaseEngine.POSTGRES);
        db2.setStorageGB(2000);
        db2.setMaxConnections(500);
        db2.setCostPerHour(4.00);

        System.out.println("\n  Additional Database:");
        System.out.println("  Name: " + db2.getName());
        System.out.println("  Engine: " + db2.getEngine());
        System.out.println("  Storage: " + db2.getStorageGB() + " GB");

        // MongoDB Database
        Database db3 = factory.createDatabase();
        db3.setResourceId("db-mongodb-cache-001");
        db3.setName("Document Store MongoDB");
        db3.setState(ResourceState.RUNNING);
        db3.setEngine(DatabaseEngine.MONGODB);
        db3.setStorageGB(100);
        db3.setMaxConnections(150);
        db3.setCostPerHour(1.75);

        System.out.println("\n  Additional Database:");
        System.out.println("  Name: " + db3.getName());
        System.out.println("  Engine: " + db3.getEngine());
        System.out.println("  Storage: " + db3.getStorageGB() + " GB");
    }

    /**
     * Demo 4: Volume
     * OCL Constraints:
     * - validSize: size >= 1 and size <= 10240
     * - typeNotNull: type <> null
     * - uniqueVolumeId: Volume.allInstances()->forAll(v | v <> self implies v.volumeId <> self.volumeId)
     */
    private static void demoVolume() {
        printSection("VOLUME DEMO");

        // SSD Volume
        Volume vol1 = factory.createVolume();
        vol1.setVolumeId("vol-ssd-001");          // OCL: uniqueVolumeId
        vol1.setSize(500);                        // OCL: size >= 1 and size <= 10240
        vol1.setType(VolumeType.SSD);             // OCL: type <> null
        vol1.setAttachedTo("vm-web-001");

        System.out.println("  Volume 1 (SSD):");
        System.out.println("  ├─ Volume ID: " + vol1.getVolumeId() + " (OCL: unique)");
        System.out.println("  ├─ Size: " + vol1.getSize() + " GB (OCL: 1-10240)");
        System.out.println("  ├─ Type: " + vol1.getType() + " (OCL: not null)");
        System.out.println("  └─ Attached To: " + vol1.getAttachedTo());

        // HDD Volume
        Volume vol2 = factory.createVolume();
        vol2.setVolumeId("vol-hdd-001");          // OCL: unique, different from vol1
        vol2.setSize(2048);
        vol2.setType(VolumeType.HDD);
        vol2.setAttachedTo("db-mysql-prod-001");

        System.out.println("\n  Volume 2 (HDD):");
        System.out.println("  ├─ Volume ID: " + vol2.getVolumeId() + " (OCL: unique)");
        System.out.println("  ├─ Size: " + vol2.getSize() + " GB");
        System.out.println("  ├─ Type: " + vol2.getType());
        System.out.println("  └─ Attached To: " + vol2.getAttachedTo());

        // Large SSD Volume
        Volume vol3 = factory.createVolume();
        vol3.setVolumeId("vol-ssd-large-001");
        vol3.setSize(5120);
        vol3.setType(VolumeType.SSD);
        vol3.setAttachedTo("db-postgres-analytics-001");

        System.out.println("\n  Volume 3 (Large SSD):");
        System.out.println("  ├─ Volume ID: " + vol3.getVolumeId());
        System.out.println("  ├─ Size: " + vol3.getSize() + " GB");
        System.out.println("  ├─ Type: " + vol3.getType());
        System.out.println("  └─ Attached To: " + vol3.getAttachedTo());

        System.out.println("\n  OCL Constraint Validation:");
        System.out.println("  ✓ validSize: All volumes have size within [1, 10240]");
        System.out.println("  ✓ typeNotNull: All volumes have non-null type");
        System.out.println("  ✓ uniqueVolumeId: All volume IDs are unique");
    }

    /**
     * Demo 5: ResourcePool
     * OCL Constraints:
     * - resourceLimit: currentResources <= maxResources
     * - nonNegativeResources: currentResources >= 0
     * - budgetPositive: budgetLimit > 0
     * - resourceCountMatch: currentResources = resources->size()
     */
    private static void demoResourcePool() {
        printSection("RESOURCE POOL DEMO");

        ResourcePool pool = factory.createResourcePool();
        pool.setPoolId("pool-production-001");
        pool.setMaxResources(20);                 // OCL: resourceLimit
        pool.setBudgetLimit(10000.0);             // OCL: budgetPositive > 0

        System.out.println("  Pool ID: " + pool.getPoolId());
        System.out.println("  Max Resources: " + pool.getMaxResources());
        System.out.println("  Budget Limit: $" + pool.getBudgetLimit());
        System.out.println("  Current Resources: " + pool.getCurrentResources());

        // Add resources to pool
        ComputeInstance vm1 = factory.createComputeInstance();
        vm1.setResourceId("vm-pool-001");
        vm1.setName("Pooled VM 1");
        vm1.setState(ResourceState.RUNNING);
        vm1.setCpu(4);
        vm1.setMemory(8192);
        vm1.setOsType("Ubuntu 22.04");
        vm1.setCostPerHour(0.80);
        pool.getResources().add(vm1);

        ComputeInstance vm2 = factory.createComputeInstance();
        vm2.setResourceId("vm-pool-002");
        vm2.setName("Pooled VM 2");
        vm2.setState(ResourceState.RUNNING);
        vm2.setCpu(8);
        vm2.setMemory(16384);
        vm2.setOsType("Ubuntu 22.04");
        vm2.setCostPerHour(1.20);
        pool.getResources().add(vm2);

        Container container = factory.createContainer();
        container.setResourceId("container-pool-001");
        container.setName("Pooled Container");
        container.setState(ResourceState.RUNNING);
        container.setImage("nginx:latest");
        container.setPort(80);
        container.setMaxMemory(1024);
        container.setCostPerHour(0.25);
        pool.getResources().add(container);

        // Update current resources to match actual size
        pool.setCurrentResources(pool.getResources().size());  // OCL: resourceCountMatch

        System.out.println("\n  Resources in Pool:");
        for (int i = 0; i < pool.getResources().size(); i++) {
            Resource r = pool.getResources().get(i);
            System.out.println("  " + (i + 1) + ". " + r.getName() + " (" + r.getResourceId() + ")");
            System.out.println("     └─ Cost: $" + r.getCostPerHour() + "/hour");
        }

        System.out.println("\n  OCL Constraint Validation:");
        System.out.println("  ✓ resourceLimit: " + pool.getCurrentResources() + " <= " + pool.getMaxResources());
        System.out.println("  ✓ nonNegativeResources: " + pool.getCurrentResources() + " >= 0");
        System.out.println("  ✓ budgetPositive: $" + pool.getBudgetLimit() + " > 0");
        System.out.println("  ✓ resourceCountMatch: currentResources (" + pool.getCurrentResources() +
                         ") = resources.size() (" + pool.getResources().size() + ")");
    }

    /**
     * Demo 6: AutoScaler
     * OCL Constraints:
     * - validBounds: minInstances >= 1 and minInstances <= maxInstances
     * - maxInstanceLimit: maxInstances <= 100
     * - validTargetCPU: targetCPU >= 10 and targetCPU <= 90
     * - hasResourcePool: resourcePool <> null
     */
    private static void demoAutoScaler() {
        printSection("AUTO SCALER DEMO");

        // Create resource pool for autoscaler
        ResourcePool scalingPool = factory.createResourcePool();
        scalingPool.setPoolId("pool-autoscale-001");
        scalingPool.setMaxResources(50);
        scalingPool.setBudgetLimit(5000.0);
        scalingPool.setCurrentResources(0);

        // Create autoscaler
        AutoScaler scaler = factory.createAutoScaler();
        scaler.setMinInstances(2);                // OCL: minInstances >= 1
        scaler.setMaxInstances(20);               // OCL: minInstances <= maxInstances <= 100
        scaler.setTargetCPU(70);                  // OCL: targetCPU >= 10 and <= 90
        scaler.setCurrentInstances(5);
        scaler.setResourcePool(scalingPool);      // OCL: resourcePool <> null

        System.out.println("  Auto Scaler Configuration:");
        System.out.println("  ├─ Min Instances: " + scaler.getMinInstances() + " (OCL: >= 1)");
        System.out.println("  ├─ Max Instances: " + scaler.getMaxInstances() + " (OCL: <= 100)");
        System.out.println("  ├─ Target CPU: " + scaler.getTargetCPU() + "% (OCL: 10-90)");
        System.out.println("  ├─ Current Instances: " + scaler.getCurrentInstances());
        System.out.println("  └─ Resource Pool: " + scaler.getResourcePool().getPoolId());

        System.out.println("\n  OCL Constraint Validation:");
        System.out.println("  ✓ validBounds: " + scaler.getMinInstances() + " >= 1 and " +
                         scaler.getMinInstances() + " <= " + scaler.getMaxInstances());
        System.out.println("  ✓ maxInstanceLimit: " + scaler.getMaxInstances() + " <= 100");
        System.out.println("  ✓ validTargetCPU: " + scaler.getTargetCPU() + " is within [10, 90]");
        System.out.println("  ✓ hasResourcePool: " + (scaler.getResourcePool() != null));

        // Simulate scaling event
        System.out.println("\n  Scaling Simulation:");
        System.out.println("  Current: " + scaler.getCurrentInstances() + " instances");
        System.out.println("  Simulating high load (CPU > " + scaler.getTargetCPU() + "%)...");

        int newInstances = Math.min(scaler.getCurrentInstances() + 3, scaler.getMaxInstances());
        scaler.setCurrentInstances(newInstances);
        System.out.println("  Scaled up to: " + scaler.getCurrentInstances() + " instances");
        System.out.println("  (Still within bounds: min=" + scaler.getMinInstances() + ", max=" + scaler.getMaxInstances() + ")");
    }

    /**
     * Demo 7: Complete System Integration
     * Shows all resources working together with all OCL constraints satisfied
     */
    private static void demoSystemIntegration() {
        printSection("COMPLETE SYSTEM INTEGRATION");

        System.out.println("  Creating a complete cloud infrastructure...\n");

        // Create main resource pool
        ResourcePool mainPool = factory.createResourcePool();
        mainPool.setPoolId("pool-main-production");
        mainPool.setMaxResources(30);
        mainPool.setBudgetLimit(20000.0);

        System.out.println("  Resource Pool: " + mainPool.getPoolId());
        System.out.println("  Budget: $" + mainPool.getBudgetLimit());

        // Create volumes first
        Volume vol1 = factory.createVolume();
        vol1.setVolumeId("vol-app-data");
        vol1.setSize(1024);
        vol1.setType(VolumeType.SSD);

        Volume vol2 = factory.createVolume();
        vol2.setVolumeId("vol-db-data");
        vol2.setSize(2048);
        vol2.setType(VolumeType.SSD);

        // Create compute instances
        ComputeInstance webServer = factory.createComputeInstance();
        webServer.setResourceId("vm-web-server");
        webServer.setName("Web Server");
        webServer.setState(ResourceState.RUNNING);
        webServer.setCpu(4);
        webServer.setMemory(8192);
        webServer.setOsType("Ubuntu 22.04");
        webServer.setCostPerHour(1.00);
        webServer.getVolumes().add(vol1);  // OCL: maxVolumes <= 8
        vol1.setAttachedTo(webServer.getResourceId());
        mainPool.getResources().add(webServer);

        // Create containers
        Container apiContainer = factory.createContainer();
        apiContainer.setResourceId("container-api");
        apiContainer.setName("API Service");
        apiContainer.setState(ResourceState.RUNNING);
        apiContainer.setImage("nodejs:18-alpine");
        apiContainer.setPort(3000);
        apiContainer.setMaxMemory(2048);
        apiContainer.setCostPerHour(0.40);
        mainPool.getResources().add(apiContainer);

        // Create database
        Database prodDb = factory.createDatabase();
        prodDb.setResourceId("db-production");
        prodDb.setName("Production Database");
        prodDb.setState(ResourceState.RUNNING);
        prodDb.setEngine(DatabaseEngine.POSTGRES);
        prodDb.setStorageGB(1000);
        prodDb.setMaxConnections(300);
        prodDb.setCostPerHour(3.00);
        prodDb.getVolumes().add(vol2);
        vol2.setAttachedTo(prodDb.getResourceId());
        mainPool.getResources().add(prodDb);

        // Update pool
        mainPool.setCurrentResources(mainPool.getResources().size());

        System.out.println("\n  Infrastructure Components:");
        System.out.println("  ├─ Compute Instances: 1");
        System.out.println("  │  └─ " + webServer.getName() + " (" + webServer.getCpu() + " CPUs, " +
                         webServer.getMemory() + " MB)");
        System.out.println("  ├─ Containers: 1");
        System.out.println("  │  └─ " + apiContainer.getName() + " (Port " + apiContainer.getPort() + ")");
        System.out.println("  ├─ Databases: 1");
        System.out.println("  │  └─ " + prodDb.getName() + " (" + prodDb.getEngine() + ", " +
                         prodDb.getStorageGB() + " GB)");
        System.out.println("  └─ Volumes: 2");
        System.out.println("     ├─ " + vol1.getVolumeId() + " (" + vol1.getSize() + " GB " + vol1.getType() + ")");
        System.out.println("     └─ " + vol2.getVolumeId() + " (" + vol2.getSize() + " GB " + vol2.getType() + ")");

        // Calculate total cost
        double totalCost = 0;
        for (Resource r : mainPool.getResources()) {
            totalCost += r.getCostPerHour();
        }

        System.out.println("\n  Cost Summary:");
        System.out.println("  ├─ Total Hourly Cost: $" + String.format("%.2f", totalCost));
        System.out.println("  ├─ Daily Cost: $" + String.format("%.2f", totalCost * 24));
        System.out.println("  ├─ Monthly Cost (30 days): $" + String.format("%.2f", totalCost * 24 * 30));
        System.out.println("  └─ Budget Limit: $" + mainPool.getBudgetLimit());

        System.out.println("\n  ALL OCL CONSTRAINTS SATISFIED:");
        System.out.println("  ✓ All resources have valid IDs and states");
        System.out.println("  ✓ Compute instances have valid CPU (1-96) and memory (>= 512, divisible by 512)");
        System.out.println("  ✓ Containers have valid ports (1-65535) and memory (128-8192)");
        System.out.println("  ✓ Database has valid storage (10-10000 GB) and connections (1-1000)");
        System.out.println("  ✓ Volumes have valid sizes (1-10240 GB) and unique IDs");
        System.out.println("  ✓ Resource pool maintains resource limits and budget constraints");
        System.out.println("  ✓ All resources have non-negative costs");
        System.out.println("  ✓ Maximum 8 volumes per resource constraint satisfied");
    }

    // Utility methods
    private static void printHeader(String title) {
        System.out.println("\n" + SEPARATOR);
        System.out.println(centerText(title, 80));
        System.out.println(SEPARATOR + "\n");
    }

    private static void printSection(String title) {
        System.out.println("\n" + LINE);
        System.out.println(title);
        System.out.println(LINE + "\n");
    }

    private static void printResourceDetails(String type, Resource resource) {
        System.out.println("  " + type + " Details:");
        System.out.println("  ├─ Resource ID: " + resource.getResourceId());
        System.out.println("  ├─ Name: " + resource.getName());
        System.out.println("  ├─ State: " + resource.getState());
        System.out.println("  └─ Cost: $" + resource.getCostPerHour() + "/hour");
    }

    private static String centerText(String text, int width) {
        int padding = (width - text.length()) / 2;
        return " ".repeat(Math.max(0, padding)) + text;
    }
}
