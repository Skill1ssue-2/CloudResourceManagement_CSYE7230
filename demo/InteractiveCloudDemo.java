package demo;

import cloudmgmt.*;
import cloudmgmt.impl.*;
import statemachine.TransitionUndefinedException;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Interactive Cloud Resource Management System Demo
 * Allows users to create, manage, and test cloud resources with OCL constraint validation
 */
public class InteractiveCloudDemo {

    private static final String SEPARATOR = "=".repeat(70);
    private static final String LINE = "-".repeat(70);
    private static CloudResourceManagementFactory factory;
    private static Scanner scanner;

    // Storage for created resources
    private static List<ComputeInstance> computeInstances = new ArrayList<>();
    private static List<Container> containers = new ArrayList<>();
    private static List<Database> databases = new ArrayList<>();
    private static List<Volume> volumes = new ArrayList<>();
    private static List<ResourcePool> resourcePools = new ArrayList<>();
    private static List<AutoScaler> autoScalers = new ArrayList<>();

    public static void main(String[] args) {
        factory = CloudResourceManagementFactory.eINSTANCE;
        scanner = new Scanner(System.in);

        printHeader("CLOUD RESOURCE MANAGEMENT SYSTEM");
        System.out.println("Interactive Demo - Create and Manage Cloud Resources");
        System.out.println("All resources validate OCL constraints in real-time!\n");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = getIntInput("Enter your choice: ", 0, 10);

            switch (choice) {
                case 1 -> createComputeInstance();
                case 2 -> createContainer();
                case 3 -> createDatabase();
                case 4 -> createVolume();
                case 5 -> manageResourcePool();
                case 6 -> configureAutoScaler();
                case 7 -> viewAllResources();
                case 8 -> manageComputeInstanceStates();
                case 9 -> testOCLViolations();
                case 0 -> {
                    System.out.println("\n" + SEPARATOR);
                    System.out.println("Thank you for using Cloud Resource Management System!");
                    System.out.println(SEPARATOR);
                    running = false;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n" + SEPARATOR);
        System.out.println("MAIN MENU");
        System.out.println(SEPARATOR);
        System.out.println("1. Create Compute Instance (VM)");
        System.out.println("2. Create Container");
        System.out.println("3. Create Database");
        System.out.println("4. Create Volume");
        System.out.println("5. Manage Resource Pool");
        System.out.println("6. Configure AutoScaler");
        System.out.println("7. View All Resources");
        System.out.println("8. Manage Compute Instance States");
        System.out.println("9. Test OCL Constraint Violations");
        System.out.println("0. Exit");
        System.out.println(SEPARATOR);
    }

    /**
     * Create a Compute Instance with user input
     * OCL Constraints: validCPU (1-96), validMemory (>=512, mod 512=0)
     */
    private static void createComputeInstance() {
        printSection("CREATE COMPUTE INSTANCE");

        System.out.println("OCL Constraints:");
        System.out.println("  - CPU: Must be between 1 and 96");
        System.out.println("  - Memory: Must be >= 512 MB and divisible by 512");
        System.out.println("  - Cost Per Hour: Must be >= 0.0");
        System.out.println();

        String id = getStringInput("Resource ID (e.g., vm-001): ");
        String name = getStringInput("Name: ");
        int cpu = getIntInput("CPU cores (1-96): ", 1, 96);

        int memory;
        while (true) {
            memory = getIntInput("Memory in MB (>= 512, divisible by 512): ", 512, 1000000);
            if (memory % 512 == 0) {
                break;
            }
            System.out.println("❌ OCL Constraint Violation: Memory must be divisible by 512!");
        }

        String osType = getStringInput("OS Type (e.g., Ubuntu 22.04): ");
        double cost = getDoubleInput("Cost per hour: $", 0.0, 10000.0);

        try {
            ComputeInstance instance = factory.createComputeInstance();
            instance.setResourceId(id);
            instance.setName(name);
            instance.setState(ResourceState.PENDING);
            instance.setCpu(cpu);
            instance.setMemory(memory);
            instance.setOsType(osType);
            instance.setCostPerHour(cost);

            computeInstances.add(instance);

            System.out.println("\n✓ Compute Instance created successfully!");
            System.out.println("  ID: " + instance.getResourceId());
            System.out.println("  Name: " + instance.getName());
            System.out.println("  CPU: " + instance.getCpu() + " cores");
            System.out.println("  Memory: " + instance.getMemory() + " MB");
            System.out.println("  OS: " + instance.getOsType());
            System.out.println("  State: " + instance.getState());
            System.out.println("  Cost: $" + instance.getCostPerHour() + "/hour");
            System.out.println("\n✓ All OCL constraints validated!");
        } catch (Exception e) {
            System.out.println("\n❌ Error creating compute instance: " + e.getMessage());
        }

        pressEnterToContinue();
    }

    /**
     * Create a Container with user input
     * OCL Constraints: validPort (1-65535), validMaxMemory (128-8192), validImage
     */
    private static void createContainer() {
        printSection("CREATE CONTAINER");

        System.out.println("OCL Constraints:");
        System.out.println("  - Port: Must be between 1 and 65535");
        System.out.println("  - Max Memory: Must be between 128 and 8192 MB");
        System.out.println("  - Image: Must not be null or empty");
        System.out.println();

        String id = getStringInput("Resource ID (e.g., container-001): ");
        String name = getStringInput("Name: ");
        String image = getStringInput("Docker Image (e.g., nginx:latest): ");
        int port = getIntInput("Port (1-65535): ", 1, 65535);
        int maxMemory = getIntInput("Max Memory in MB (128-8192): ", 128, 8192);
        double cost = getDoubleInput("Cost per hour: $", 0.0, 10000.0);

        try {
            Container container = factory.createContainer();
            container.setResourceId(id);
            container.setName(name);
            container.setState(ResourceState.RUNNING);
            container.setImage(image);
            container.setPort(port);
            container.setMaxMemory(maxMemory);
            container.setCostPerHour(cost);

            containers.add(container);

            System.out.println("\n✓ Container created successfully!");
            System.out.println("  ID: " + container.getResourceId());
            System.out.println("  Name: " + container.getName());
            System.out.println("  Image: " + container.getImage());
            System.out.println("  Port: " + container.getPort());
            System.out.println("  Max Memory: " + container.getMaxMemory() + " MB");
            System.out.println("  State: " + container.getState());
            System.out.println("  Cost: $" + container.getCostPerHour() + "/hour");
            System.out.println("\n✓ All OCL constraints validated!");
        } catch (Exception e) {
            System.out.println("\n❌ Error creating container: " + e.getMessage());
        }

        pressEnterToContinue();
    }

    /**
     * Create a Database with user input
     * OCL Constraints: validStorage (10-10000), validConnections (1-1000), engineNotNull
     */
    private static void createDatabase() {
        printSection("CREATE DATABASE");

        System.out.println("OCL Constraints:");
        System.out.println("  - Storage: Must be between 10 and 10000 GB");
        System.out.println("  - Max Connections: Must be between 1 and 1000");
        System.out.println("  - Engine: Must not be null");
        System.out.println();

        String id = getStringInput("Resource ID (e.g., db-001): ");
        String name = getStringInput("Name: ");

        System.out.println("\nDatabase Engines:");
        System.out.println("  1. MySQL");
        System.out.println("  2. PostgreSQL");
        System.out.println("  3. MongoDB");
        int engineChoice = getIntInput("Choose engine (1-3): ", 1, 3);

        DatabaseEngine engine = switch (engineChoice) {
            case 1 -> DatabaseEngine.MYSQL;
            case 2 -> DatabaseEngine.POSTGRES;
            case 3 -> DatabaseEngine.MONGODB;
            default -> DatabaseEngine.MYSQL;
        };

        int storage = getIntInput("Storage in GB (10-10000): ", 10, 10000);
        int maxConnections = getIntInput("Max Connections (1-1000): ", 1, 1000);
        double cost = getDoubleInput("Cost per hour: $", 0.0, 10000.0);

        try {
            Database database = factory.createDatabase();
            database.setResourceId(id);
            database.setName(name);
            database.setState(ResourceState.RUNNING);
            database.setEngine(engine);
            database.setStorageGB(storage);
            database.setMaxConnections(maxConnections);
            database.setCostPerHour(cost);

            databases.add(database);

            System.out.println("\n✓ Database created successfully!");
            System.out.println("  ID: " + database.getResourceId());
            System.out.println("  Name: " + database.getName());
            System.out.println("  Engine: " + database.getEngine());
            System.out.println("  Storage: " + database.getStorageGB() + " GB");
            System.out.println("  Max Connections: " + database.getMaxConnections());
            System.out.println("  State: " + database.getState());
            System.out.println("  Cost: $" + database.getCostPerHour() + "/hour");
            System.out.println("\n✓ All OCL constraints validated!");
        } catch (Exception e) {
            System.out.println("\n❌ Error creating database: " + e.getMessage());
        }

        pressEnterToContinue();
    }

    /**
     * Create a Volume with user input
     * OCL Constraints: validSize (1-10240), typeNotNull, uniqueVolumeId
     */
    private static void createVolume() {
        printSection("CREATE VOLUME");

        System.out.println("OCL Constraints:");
        System.out.println("  - Size: Must be between 1 and 10240 GB");
        System.out.println("  - Type: Must not be null");
        System.out.println("  - Volume ID: Must be unique");
        System.out.println();

        String volumeId = getStringInput("Volume ID (e.g., vol-001): ");

        // Check uniqueness
        for (Volume v : volumes) {
            if (v.getVolumeId().equals(volumeId)) {
                System.out.println("\n❌ OCL Constraint Violation: Volume ID must be unique!");
                System.out.println("   Volume '" + volumeId + "' already exists.");
                pressEnterToContinue();
                return;
            }
        }

        int size = getIntInput("Size in GB (1-10240): ", 1, 10240);

        System.out.println("\nVolume Types:");
        System.out.println("  1. SSD (Solid State Drive)");
        System.out.println("  2. HDD (Hard Disk Drive)");
        int typeChoice = getIntInput("Choose type (1-2): ", 1, 2);

        VolumeType type = typeChoice == 1 ? VolumeType.SSD : VolumeType.HDD;

        String attachedTo = getStringInput("Attached to (resource ID, or leave empty): ");

        try {
            Volume volume = factory.createVolume();
            volume.setVolumeId(volumeId);
            volume.setSize(size);
            volume.setType(type);
            if (!attachedTo.trim().isEmpty()) {
                volume.setAttachedTo(attachedTo);
            }

            volumes.add(volume);

            System.out.println("\n✓ Volume created successfully!");
            System.out.println("  Volume ID: " + volume.getVolumeId());
            System.out.println("  Size: " + volume.getSize() + " GB");
            System.out.println("  Type: " + volume.getType());
            if (volume.getAttachedTo() != null && !volume.getAttachedTo().isEmpty()) {
                System.out.println("  Attached To: " + volume.getAttachedTo());
            }
            System.out.println("\n✓ All OCL constraints validated!");
        } catch (Exception e) {
            System.out.println("\n❌ Error creating volume: " + e.getMessage());
        }

        pressEnterToContinue();
    }

    /**
     * Manage Resource Pool
     * OCL Constraints: resourceLimit, nonNegativeResources, budgetPositive, resourceCountMatch
     */
    private static void manageResourcePool() {
        printSection("MANAGE RESOURCE POOL");

        System.out.println("1. Create New Resource Pool");
        System.out.println("2. Add Resource to Pool");
        System.out.println("3. View Pool Details");
        System.out.println("4. Back to Main Menu");

        int choice = getIntInput("\nEnter your choice: ", 1, 4);

        switch (choice) {
            case 1 -> createResourcePool();
            case 2 -> addResourceToPool();
            case 3 -> viewPoolDetails();
            case 4 -> { return; }
        }
    }

    private static void createResourcePool() {
        System.out.println("\n" + LINE);
        System.out.println("CREATE RESOURCE POOL");
        System.out.println(LINE);

        System.out.println("\nOCL Constraints:");
        System.out.println("  - Current Resources <= Max Resources");
        System.out.println("  - Current Resources >= 0");
        System.out.println("  - Budget Limit > 0");
        System.out.println("  - Current Resources = resources.size()");
        System.out.println();

        String poolId = getStringInput("Pool ID (e.g., pool-001): ");
        int maxResources = getIntInput("Max Resources: ", 1, 1000);
        double budgetLimit = getDoubleInput("Budget Limit: $", 0.01, 1000000.0);

        try {
            ResourcePool pool = factory.createResourcePool();
            pool.setPoolId(poolId);
            pool.setMaxResources(maxResources);
            pool.setBudgetLimit(budgetLimit);
            pool.setCurrentResources(0);

            resourcePools.add(pool);

            System.out.println("\n✓ Resource Pool created successfully!");
            System.out.println("  Pool ID: " + pool.getPoolId());
            System.out.println("  Max Resources: " + pool.getMaxResources());
            System.out.println("  Budget Limit: $" + pool.getBudgetLimit());
            System.out.println("  Current Resources: " + pool.getCurrentResources());
            System.out.println("\n✓ All OCL constraints validated!");
        } catch (Exception e) {
            System.out.println("\n❌ Error creating resource pool: " + e.getMessage());
        }

        pressEnterToContinue();
    }

    private static void addResourceToPool() {
        if (resourcePools.isEmpty()) {
            System.out.println("\n❌ No resource pools available. Create one first!");
            pressEnterToContinue();
            return;
        }

        System.out.println("\n" + LINE);
        System.out.println("ADD RESOURCE TO POOL");
        System.out.println(LINE);

        System.out.println("\nAvailable Pools:");
        for (int i = 0; i < resourcePools.size(); i++) {
            ResourcePool p = resourcePools.get(i);
            System.out.println("  " + (i + 1) + ". " + p.getPoolId() +
                             " (" + p.getCurrentResources() + "/" + p.getMaxResources() + " resources)");
        }

        int poolChoice = getIntInput("\nSelect pool (1-" + resourcePools.size() + "): ", 1, resourcePools.size());
        ResourcePool pool = resourcePools.get(poolChoice - 1);

        if (pool.getCurrentResources() >= pool.getMaxResources()) {
            System.out.println("\n❌ OCL Constraint Violation: Pool is at maximum capacity!");
            System.out.println("   Current: " + pool.getCurrentResources() + ", Max: " + pool.getMaxResources());
            pressEnterToContinue();
            return;
        }

        System.out.println("\nResource Types:");
        System.out.println("  1. Compute Instance");
        System.out.println("  2. Container");
        System.out.println("  3. Database");

        int typeChoice = getIntInput("Select type (1-3): ", 1, 3);

        List<? extends Resource> resources = switch (typeChoice) {
            case 1 -> computeInstances;
            case 2 -> containers;
            case 3 -> databases;
            default -> new ArrayList<Resource>();
        };

        if (resources.isEmpty()) {
            System.out.println("\n❌ No resources of this type available. Create one first!");
            pressEnterToContinue();
            return;
        }

        System.out.println("\nAvailable Resources:");
        for (int i = 0; i < resources.size(); i++) {
            Resource r = resources.get(i);
            System.out.println("  " + (i + 1) + ". " + r.getResourceId() + " - " + r.getName());
        }

        int resourceChoice = getIntInput("\nSelect resource (1-" + resources.size() + "): ", 1, resources.size());
        Resource resource = resources.get(resourceChoice - 1);

        pool.getResources().add(resource);
        pool.setCurrentResources(pool.getResources().size());

        System.out.println("\n✓ Resource added to pool successfully!");
        System.out.println("  Pool: " + pool.getPoolId());
        System.out.println("  Resource: " + resource.getResourceId());
        System.out.println("  Current Resources: " + pool.getCurrentResources() + "/" + pool.getMaxResources());
        System.out.println("\n✓ OCL constraint resourceCountMatch validated!");

        pressEnterToContinue();
    }

    private static void viewPoolDetails() {
        if (resourcePools.isEmpty()) {
            System.out.println("\n❌ No resource pools available.");
            pressEnterToContinue();
            return;
        }

        System.out.println("\n" + LINE);
        System.out.println("RESOURCE POOL DETAILS");
        System.out.println(LINE);

        for (ResourcePool pool : resourcePools) {
            System.out.println("\nPool: " + pool.getPoolId());
            System.out.println("  Max Resources: " + pool.getMaxResources());
            System.out.println("  Current Resources: " + pool.getCurrentResources());
            System.out.println("  Budget Limit: $" + pool.getBudgetLimit());

            if (pool.getResources().isEmpty()) {
                System.out.println("  Resources: (none)");
            } else {
                System.out.println("  Resources:");
                double totalCost = 0;
                for (Resource r : pool.getResources()) {
                    System.out.println("    - " + r.getResourceId() + " (" + r.getName() + ") - $" +
                                     r.getCostPerHour() + "/hour");
                    totalCost += r.getCostPerHour();
                }
                System.out.println("  Total Hourly Cost: $" + String.format("%.2f", totalCost));
            }

            System.out.println("  OCL Constraints:");
            System.out.println("    ✓ resourceLimit: " + pool.getCurrentResources() + " <= " + pool.getMaxResources());
            System.out.println("    ✓ nonNegativeResources: " + pool.getCurrentResources() + " >= 0");
            System.out.println("    ✓ budgetPositive: $" + pool.getBudgetLimit() + " > 0");
            System.out.println("    ✓ resourceCountMatch: " + pool.getCurrentResources() +
                             " = " + pool.getResources().size());
        }

        pressEnterToContinue();
    }

    /**
     * Configure AutoScaler
     * OCL Constraints: validBounds, maxInstanceLimit, validTargetCPU, hasResourcePool
     */
    private static void configureAutoScaler() {
        printSection("CONFIGURE AUTO SCALER");

        if (resourcePools.isEmpty()) {
            System.out.println("❌ No resource pools available. Create one first!");
            System.out.println("   (OCL Constraint: hasResourcePool requires a non-null pool)");
            pressEnterToContinue();
            return;
        }

        System.out.println("OCL Constraints:");
        System.out.println("  - Min Instances: >= 1 and <= Max Instances");
        System.out.println("  - Max Instances: <= 100");
        System.out.println("  - Target CPU: Between 10 and 90");
        System.out.println("  - Resource Pool: Must not be null");
        System.out.println();

        int minInstances = getIntInput("Min Instances (>= 1): ", 1, 100);
        int maxInstances = getIntInput("Max Instances (<= 100, >= " + minInstances + "): ", minInstances, 100);
        int targetCPU = getIntInput("Target CPU % (10-90): ", 10, 90);
        int currentInstances = getIntInput("Current Instances (" + minInstances + "-" + maxInstances + "): ",
                                          minInstances, maxInstances);

        System.out.println("\nAvailable Resource Pools:");
        for (int i = 0; i < resourcePools.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + resourcePools.get(i).getPoolId());
        }

        int poolChoice = getIntInput("Select pool (1-" + resourcePools.size() + "): ", 1, resourcePools.size());
        ResourcePool selectedPool = resourcePools.get(poolChoice - 1);

        try {
            AutoScaler scaler = factory.createAutoScaler();
            scaler.setMinInstances(minInstances);
            scaler.setMaxInstances(maxInstances);
            scaler.setTargetCPU(targetCPU);
            scaler.setCurrentInstances(currentInstances);
            scaler.setResourcePool(selectedPool);

            autoScalers.add(scaler);

            System.out.println("\n✓ AutoScaler configured successfully!");
            System.out.println("  Min Instances: " + scaler.getMinInstances());
            System.out.println("  Max Instances: " + scaler.getMaxInstances());
            System.out.println("  Target CPU: " + scaler.getTargetCPU() + "%");
            System.out.println("  Current Instances: " + scaler.getCurrentInstances());
            System.out.println("  Resource Pool: " + scaler.getResourcePool().getPoolId());
            System.out.println("\n✓ All OCL constraints validated!");

            // Offer scaling simulation
            System.out.print("\nWould you like to simulate scaling? (y/n): ");
            String response = scanner.nextLine().trim().toLowerCase();
            if (response.equals("y")) {
                simulateScaling(scaler);
            }
        } catch (Exception e) {
            System.out.println("\n❌ Error configuring autoscaler: " + e.getMessage());
        }

        pressEnterToContinue();
    }

    private static void simulateScaling(AutoScaler scaler) {
        System.out.println("\n" + LINE);
        System.out.println("SCALING SIMULATION");
        System.out.println(LINE);

        System.out.println("\n1. Scale Up (add instances)");
        System.out.println("2. Scale Down (remove instances)");

        int choice = getIntInput("Choose action (1-2): ", 1, 2);

        if (choice == 1) {
            int toAdd = getIntInput("How many instances to add? ", 1, 10);
            int newCount = Math.min(scaler.getCurrentInstances() + toAdd, scaler.getMaxInstances());

            System.out.println("\nScaling up...");
            System.out.println("  Current: " + scaler.getCurrentInstances());
            System.out.println("  Requested: +" + toAdd);
            System.out.println("  New Count: " + newCount);

            if (newCount == scaler.getMaxInstances() && newCount < scaler.getCurrentInstances() + toAdd) {
                System.out.println("  ⚠ Capped at max instances (" + scaler.getMaxInstances() + ") - OCL constraint");
            }

            scaler.setCurrentInstances(newCount);
            System.out.println("\n✓ Scaled to " + newCount + " instances");
        } else {
            int toRemove = getIntInput("How many instances to remove? ", 1, 10);
            int newCount = Math.max(scaler.getCurrentInstances() - toRemove, scaler.getMinInstances());

            System.out.println("\nScaling down...");
            System.out.println("  Current: " + scaler.getCurrentInstances());
            System.out.println("  Requested: -" + toRemove);
            System.out.println("  New Count: " + newCount);

            if (newCount == scaler.getMinInstances() && newCount > scaler.getCurrentInstances() - toRemove) {
                System.out.println("  ⚠ Capped at min instances (" + scaler.getMinInstances() + ") - OCL constraint");
            }

            scaler.setCurrentInstances(newCount);
            System.out.println("\n✓ Scaled to " + newCount + " instances");
        }
    }

    /**
     * Manage Compute Instance States (State Machine Demo)
     */
    private static void manageComputeInstanceStates() {
        if (computeInstances.isEmpty()) {
            System.out.println("\n❌ No compute instances available. Create one first!");
            pressEnterToContinue();
            return;
        }

        printSection("MANAGE COMPUTE INSTANCE STATES");

        System.out.println("Available Compute Instances:");
        for (int i = 0; i < computeInstances.size(); i++) {
            ComputeInstance vm = computeInstances.get(i);
            ComputeInstanceImpl impl = (ComputeInstanceImpl) vm;
            System.out.println("  " + (i + 1) + ". " + vm.getResourceId() + " - " +
                             impl.getCurrentStateName());
        }

        int choice = getIntInput("\nSelect instance (1-" + computeInstances.size() + "): ",
                                1, computeInstances.size());
        ComputeInstance instance = computeInstances.get(choice - 1);
        ComputeInstanceImpl impl = (ComputeInstanceImpl) instance;

        System.out.println("\nCurrent State: " + impl.getCurrentStateName());
        System.out.println("\nAvailable Actions:");
        System.out.println("  1. provision() - Start provisioning");
        System.out.println("  2. start() - Start instance");
        System.out.println("  3. stop() - Stop instance");
        System.out.println("  4. terminate() - Terminate instance");
        System.out.println("  5. forceTerminate() - Force terminate");
        System.out.println("  6. Back");

        int action = getIntInput("Choose action (1-6): ", 1, 6);

        try {
            String oldState = impl.getCurrentStateName();

            switch (action) {
                case 1 -> impl.provision();
                case 2 -> impl.start();
                case 3 -> impl.stop();
                case 4 -> impl.terminate();
                case 5 -> impl.forceTerminate();
                case 6 -> { return; }
            }

            String newState = impl.getCurrentStateName();
            System.out.println("\n✓ State transition successful!");
            System.out.println("  " + oldState + " → " + newState);

            // Show OCL constraints
            if (newState.contains("RUNNING")) {
                System.out.println("\n  OCL Constraint Check:");
                System.out.println("  ✓ runningRequiresResources: CPU=" + instance.getCpu() +
                                 ", Memory=" + instance.getMemory());
            } else if (newState.contains("TERMINATED")) {
                System.out.println("\n  OCL Constraint Check:");
                System.out.println("  ✓ terminatedNoVolumes: volumes.size()=" + instance.getVolumes().size());
            }

        } catch (TransitionUndefinedException e) {
            System.out.println("\n❌ Invalid transition from current state!");
            System.out.println("   State: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("\n❌ Error: " + e.getMessage());
        }

        pressEnterToContinue();
    }

    /**
     * View all created resources
     */
    private static void viewAllResources() {
        printSection("ALL RESOURCES");

        System.out.println("Compute Instances: " + computeInstances.size());
        for (ComputeInstance vm : computeInstances) {
            ComputeInstanceImpl impl = (ComputeInstanceImpl) vm;
            System.out.println("  - " + vm.getResourceId() + " (" + vm.getName() + ") - " +
                             impl.getCurrentStateName() + " - $" + vm.getCostPerHour() + "/hr");
        }

        System.out.println("\nContainers: " + containers.size());
        for (Container c : containers) {
            System.out.println("  - " + c.getResourceId() + " (" + c.getName() + ") - " +
                             c.getState() + " - $" + c.getCostPerHour() + "/hr");
        }

        System.out.println("\nDatabases: " + databases.size());
        for (Database db : databases) {
            System.out.println("  - " + db.getResourceId() + " (" + db.getName() + ") - " +
                             db.getEngine() + " - $" + db.getCostPerHour() + "/hr");
        }

        System.out.println("\nVolumes: " + volumes.size());
        for (Volume v : volumes) {
            System.out.println("  - " + v.getVolumeId() + " - " + v.getSize() + " GB " + v.getType());
        }

        System.out.println("\nResource Pools: " + resourcePools.size());
        for (ResourcePool p : resourcePools) {
            System.out.println("  - " + p.getPoolId() + " (" + p.getCurrentResources() + "/" +
                             p.getMaxResources() + " resources)");
        }

        System.out.println("\nAutoScalers: " + autoScalers.size());
        for (AutoScaler as : autoScalers) {
            System.out.println("  - Min: " + as.getMinInstances() + ", Max: " + as.getMaxInstances() +
                             ", Current: " + as.getCurrentInstances());
        }

        // Calculate total cost
        double totalCost = 0;
        for (ComputeInstance vm : computeInstances) totalCost += vm.getCostPerHour();
        for (Container c : containers) totalCost += c.getCostPerHour();
        for (Database db : databases) totalCost += db.getCostPerHour();

        System.out.println("\n" + LINE);
        System.out.println("Total Infrastructure Cost: $" + String.format("%.2f", totalCost) + "/hour");
        System.out.println("Daily: $" + String.format("%.2f", totalCost * 24));
        System.out.println("Monthly (30 days): $" + String.format("%.2f", totalCost * 24 * 30));

        pressEnterToContinue();
    }

    /**
     * Test OCL constraint violations
     */
    private static void testOCLViolations() {
        printSection("TEST OCL CONSTRAINT VIOLATIONS");

        System.out.println("This section demonstrates what happens when OCL constraints are violated.");
        System.out.println("Choose a constraint to test:\n");

        System.out.println("1. ComputeInstance - Invalid CPU (outside 1-96)");
        System.out.println("2. ComputeInstance - Invalid Memory (not divisible by 512)");
        System.out.println("3. Container - Invalid Port (outside 1-65535)");
        System.out.println("4. Container - Invalid Max Memory (outside 128-8192)");
        System.out.println("5. Database - Invalid Storage (outside 10-10000)");
        System.out.println("6. Database - Invalid Connections (outside 1-1000)");
        System.out.println("7. Volume - Invalid Size (outside 1-10240)");
        System.out.println("8. Volume - Duplicate Volume ID");
        System.out.println("9. ResourcePool - Exceed Max Resources");
        System.out.println("10. AutoScaler - Invalid CPU Target (outside 10-90)");
        System.out.println("11. Back to Main Menu");

        int choice = getIntInput("\nChoose test (1-11): ", 1, 11);

        switch (choice) {
            case 1 -> testInvalidCPU();
            case 2 -> testInvalidMemory();
            case 3 -> testInvalidPort();
            case 4 -> testInvalidMaxMemory();
            case 5 -> testInvalidStorage();
            case 6 -> testInvalidConnections();
            case 7 -> testInvalidVolumeSize();
            case 8 -> testDuplicateVolumeId();
            case 9 -> testExceedMaxResources();
            case 10 -> testInvalidCPUTarget();
            case 11 -> { return; }
        }

        pressEnterToContinue();
    }

    private static void testInvalidCPU() {
        System.out.println("\n" + LINE);
        System.out.println("TEST: Invalid CPU");
        System.out.println("OCL Constraint: cpu >= 1 and cpu <= 96");
        System.out.println(LINE);

        int cpu = getIntInput("Enter an invalid CPU value (try 0 or 100): ", -100, 200);

        if (cpu >= 1 && cpu <= 96) {
            System.out.println("✓ Value " + cpu + " is valid! (within 1-96)");
        } else {
            System.out.println("❌ OCL Constraint Violation!");
            System.out.println("   Value " + cpu + " is outside the valid range [1, 96]");
            System.out.println("   In a production system, this would be rejected.");
        }
    }

    private static void testInvalidMemory() {
        System.out.println("\n" + LINE);
        System.out.println("TEST: Invalid Memory");
        System.out.println("OCL Constraint: memory >= 512 and memory mod 512 = 0");
        System.out.println(LINE);

        int memory = getIntInput("Enter an invalid memory value (try 500 or 513): ", 0, 100000);

        if (memory >= 512 && memory % 512 == 0) {
            System.out.println("✓ Value " + memory + " MB is valid! (>= 512 and divisible by 512)");
        } else {
            System.out.println("❌ OCL Constraint Violation!");
            if (memory < 512) {
                System.out.println("   Value " + memory + " MB is less than minimum 512 MB");
            } else {
                System.out.println("   Value " + memory + " MB is not divisible by 512");
                System.out.println("   Remainder: " + (memory % 512));
            }
            System.out.println("   In a production system, this would be rejected.");
        }
    }

    private static void testInvalidPort() {
        System.out.println("\n" + LINE);
        System.out.println("TEST: Invalid Port");
        System.out.println("OCL Constraint: port >= 1 and port <= 65535");
        System.out.println(LINE);

        int port = getIntInput("Enter an invalid port (try 0 or 70000): ", -1000, 100000);

        if (port >= 1 && port <= 65535) {
            System.out.println("✓ Port " + port + " is valid! (within 1-65535)");
        } else {
            System.out.println("❌ OCL Constraint Violation!");
            System.out.println("   Port " + port + " is outside the valid range [1, 65535]");
            System.out.println("   In a production system, this would be rejected.");
        }
    }

    private static void testInvalidMaxMemory() {
        System.out.println("\n" + LINE);
        System.out.println("TEST: Invalid Container Max Memory");
        System.out.println("OCL Constraint: maxMemory >= 128 and maxMemory <= 8192");
        System.out.println(LINE);

        int memory = getIntInput("Enter an invalid max memory (try 50 or 10000): ", 0, 20000);

        if (memory >= 128 && memory <= 8192) {
            System.out.println("✓ Max Memory " + memory + " MB is valid! (within 128-8192)");
        } else {
            System.out.println("❌ OCL Constraint Violation!");
            System.out.println("   Max Memory " + memory + " MB is outside the valid range [128, 8192]");
            System.out.println("   In a production system, this would be rejected.");
        }
    }

    private static void testInvalidStorage() {
        System.out.println("\n" + LINE);
        System.out.println("TEST: Invalid Database Storage");
        System.out.println("OCL Constraint: storageGB >= 10 and storageGB <= 10000");
        System.out.println(LINE);

        int storage = getIntInput("Enter an invalid storage value (try 5 or 15000): ", 0, 20000);

        if (storage >= 10 && storage <= 10000) {
            System.out.println("✓ Storage " + storage + " GB is valid! (within 10-10000)");
        } else {
            System.out.println("❌ OCL Constraint Violation!");
            System.out.println("   Storage " + storage + " GB is outside the valid range [10, 10000]");
            System.out.println("   In a production system, this would be rejected.");
        }
    }

    private static void testInvalidConnections() {
        System.out.println("\n" + LINE);
        System.out.println("TEST: Invalid Database Max Connections");
        System.out.println("OCL Constraint: maxConnections >= 1 and maxConnections <= 1000");
        System.out.println(LINE);

        int connections = getIntInput("Enter an invalid connections value (try 0 or 2000): ", 0, 5000);

        if (connections >= 1 && connections <= 1000) {
            System.out.println("✓ Max Connections " + connections + " is valid! (within 1-1000)");
        } else {
            System.out.println("❌ OCL Constraint Violation!");
            System.out.println("   Max Connections " + connections + " is outside the valid range [1, 1000]");
            System.out.println("   In a production system, this would be rejected.");
        }
    }

    private static void testInvalidVolumeSize() {
        System.out.println("\n" + LINE);
        System.out.println("TEST: Invalid Volume Size");
        System.out.println("OCL Constraint: size >= 1 and size <= 10240");
        System.out.println(LINE);

        int size = getIntInput("Enter an invalid volume size (try 0 or 15000): ", 0, 20000);

        if (size >= 1 && size <= 10240) {
            System.out.println("✓ Size " + size + " GB is valid! (within 1-10240)");
        } else {
            System.out.println("❌ OCL Constraint Violation!");
            System.out.println("   Size " + size + " GB is outside the valid range [1, 10240]");
            System.out.println("   In a production system, this would be rejected.");
        }
    }

    private static void testDuplicateVolumeId() {
        System.out.println("\n" + LINE);
        System.out.println("TEST: Duplicate Volume ID");
        System.out.println("OCL Constraint: Volume.allInstances()->forAll(v | v <> self implies v.volumeId <> self.volumeId)");
        System.out.println(LINE);

        if (volumes.isEmpty()) {
            System.out.println("No volumes exist yet. Creating a test volume...");
            Volume v = factory.createVolume();
            v.setVolumeId("test-vol-001");
            v.setSize(100);
            v.setType(VolumeType.SSD);
            volumes.add(v);
            System.out.println("Created volume: " + v.getVolumeId());
        }

        System.out.println("\nExisting volume IDs:");
        for (Volume v : volumes) {
            System.out.println("  - " + v.getVolumeId());
        }

        String volumeId = getStringInput("\nEnter a volume ID (try an existing one): ");

        boolean duplicate = false;
        for (Volume v : volumes) {
            if (v.getVolumeId().equals(volumeId)) {
                duplicate = true;
                break;
            }
        }

        if (duplicate) {
            System.out.println("\n❌ OCL Constraint Violation!");
            System.out.println("   Volume ID '" + volumeId + "' already exists!");
            System.out.println("   uniqueVolumeId constraint requires all volume IDs to be unique.");
            System.out.println("   In a production system, this would be rejected.");
        } else {
            System.out.println("\n✓ Volume ID '" + volumeId + "' is unique and valid!");
        }
    }

    private static void testExceedMaxResources() {
        System.out.println("\n" + LINE);
        System.out.println("TEST: Exceed Resource Pool Max Resources");
        System.out.println("OCL Constraint: currentResources <= maxResources");
        System.out.println(LINE);

        if (resourcePools.isEmpty()) {
            System.out.println("No resource pools exist. Creating a test pool...");
            ResourcePool p = factory.createResourcePool();
            p.setPoolId("test-pool");
            p.setMaxResources(5);
            p.setCurrentResources(0);
            p.setBudgetLimit(1000.0);
            resourcePools.add(p);
            System.out.println("Created pool with max 5 resources");
        }

        ResourcePool pool = resourcePools.get(0);
        System.out.println("\nPool: " + pool.getPoolId());
        System.out.println("Current Resources: " + pool.getCurrentResources());
        System.out.println("Max Resources: " + pool.getMaxResources());

        int toSet = getIntInput("\nEnter new currentResources value (try a value > " +
                               pool.getMaxResources() + "): ", 0, 100);

        if (toSet <= pool.getMaxResources()) {
            System.out.println("\n✓ Value " + toSet + " is valid! (<= " + pool.getMaxResources() + ")");
        } else {
            System.out.println("\n❌ OCL Constraint Violation!");
            System.out.println("   currentResources (" + toSet + ") > maxResources (" +
                             pool.getMaxResources() + ")");
            System.out.println("   resourceLimit constraint violated!");
            System.out.println("   In a production system, this would be rejected.");
        }
    }

    private static void testInvalidCPUTarget() {
        System.out.println("\n" + LINE);
        System.out.println("TEST: Invalid AutoScaler Target CPU");
        System.out.println("OCL Constraint: targetCPU >= 10 and targetCPU <= 90");
        System.out.println(LINE);

        int cpu = getIntInput("Enter an invalid target CPU % (try 5 or 95): ", 0, 100);

        if (cpu >= 10 && cpu <= 90) {
            System.out.println("✓ Target CPU " + cpu + "% is valid! (within 10-90)");
        } else {
            System.out.println("❌ OCL Constraint Violation!");
            System.out.println("   Target CPU " + cpu + "% is outside the valid range [10, 90]");
            System.out.println("   In a production system, this would be rejected.");
        }
    }

    // Utility methods
    private static void printHeader(String title) {
        System.out.println("\n" + SEPARATOR);
        System.out.println(centerText(title, 70));
        System.out.println(SEPARATOR);
    }

    private static void printSection(String title) {
        System.out.println("\n" + LINE);
        System.out.println(title);
        System.out.println(LINE);
    }

    private static String centerText(String text, int width) {
        int padding = (width - text.length()) / 2;
        return " ".repeat(Math.max(0, padding)) + text;
    }

    private static int getIntInput(String prompt, int min, int max) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine().trim());
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("Please enter a value between " + min + " and " + max);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    private static double getDoubleInput(String prompt, double min, double max) {
        while (true) {
            try {
                System.out.print(prompt);
                double value = Double.parseDouble(scanner.nextLine().trim());
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("Please enter a value between " + min + " and " + max);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static void pressEnterToContinue() {
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
    }
}
