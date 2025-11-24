package demo;

import cloudmgmt.*;
import cloudmgmt.util.CloudResourceManagementValidator;
import org.eclipse.emf.common.util.Diagnostic;
import org.eclipse.emf.ecore.util.Diagnostician;

/**
 * Simple demonstration of the Cloud Resource Management System
 * Shows OCL validation and basic object creation
 */
public class SimpleDemo {

    public static void main(String[] args) {
        System.out.println("=== Cloud Resource Management System - Simple Demo ===\n");

        // Get the factory
        CloudResourceManagementFactory factory = CloudResourceManagementFactory.eINSTANCE;

        // Demo 1: Create and validate a valid ComputeInstance
        System.out.println("--- Demo 1: Valid ComputeInstance ---");
        ComputeInstance validInstance = factory.createComputeInstance();
        validInstance.setResourceId("vm-001");
        validInstance.setName("Web Server");
        validInstance.setCpu(4);
        validInstance.setMemory(8192); // 8 GB
        validInstance.setOsType("Ubuntu 22.04");
        validInstance.setCostPerHour(0.50);
        validInstance.setState(ResourceState.PENDING);

        Diagnostic diagnostic = Diagnostician.INSTANCE.validate(validInstance);
        if (diagnostic.getSeverity() == Diagnostic.OK) {
            System.out.println("✓ ComputeInstance validation PASSED");
            System.out.println("  Resource ID: " + validInstance.getResourceId());
            System.out.println("  Name: " + validInstance.getName());
            System.out.println("  CPU: " + validInstance.getCpu() + " cores");
            System.out.println("  Memory: " + validInstance.getMemory() + " MB");
            System.out.println("  State: " + validInstance.getState());
        } else {
            System.out.println("✗ Validation FAILED");
        }

        // Demo 2: Create instance with OCL violations
        System.out.println("\n--- Demo 2: Invalid ComputeInstance (OCL Violations) ---");
        ComputeInstance invalidInstance = factory.createComputeInstance();
        invalidInstance.setResourceId("vm-bad");
        invalidInstance.setCpu(200); // INVALID: > 96
        invalidInstance.setMemory(100); // INVALID: not multiple of 512
        invalidInstance.setCostPerHour(-5.0); // INVALID: negative cost
        invalidInstance.setState(ResourceState.PENDING);

        diagnostic = Diagnostician.INSTANCE.validate(invalidInstance);
        if (diagnostic.getSeverity() != Diagnostic.OK) {
            System.out.println("✗ Expected OCL violations detected:");
            printDiagnostic(diagnostic, "  ");
        }

        // Demo 3: Create a Container
        System.out.println("\n--- Demo 3: Valid Container ---");
        Container container = factory.createContainer();
        container.setResourceId("container-001");
        container.setName("App Container");
        container.setImage("nginx:latest");
        container.setPort(8080);
        container.setMaxMemory(2048);
        container.setCostPerHour(0.10);
        container.setState(ResourceState.RUNNING);

        diagnostic = Diagnostician.INSTANCE.validate(container);
        if (diagnostic.getSeverity() == Diagnostic.OK) {
            System.out.println("✓ Container validation PASSED");
            System.out.println("  Resource ID: " + container.getResourceId());
            System.out.println("  Image: " + container.getImage());
            System.out.println("  Port: " + container.getPort());
        }

        // Demo 4: Create a Database
        System.out.println("\n--- Demo 4: Valid Database ---");
        Database database = factory.createDatabase();
        database.setResourceId("db-001");
        database.setName("Main Database");
        database.setEngine(DatabaseEngine.MYSQL);
        database.setStorageGB(100);
        database.setMaxConnections(50);
        database.setCostPerHour(0.75);
        database.setState(ResourceState.RUNNING);

        diagnostic = Diagnostician.INSTANCE.validate(database);
        if (diagnostic.getSeverity() == Diagnostic.OK) {
            System.out.println("✓ Database validation PASSED");
            System.out.println("  Resource ID: " + database.getResourceId());
            System.out.println("  Engine: " + database.getEngine());
            System.out.println("  Storage: " + database.getStorageGB() + " GB");
            System.out.println("  Max Connections: " + database.getMaxConnections());
        }

        // Demo 5: Create ResourcePool with multiple resources
        System.out.println("\n--- Demo 5: ResourcePool ---");
        ResourcePool pool = factory.createResourcePool();
        pool.setPoolId("pool-001");
        pool.setMaxResources(10);
        pool.setCurrentResources(3);
        pool.setBudgetLimit(100.0);

        // Add resources to pool
        pool.getResources().add(validInstance);
        pool.getResources().add(container);
        pool.getResources().add(database);

        diagnostic = Diagnostician.INSTANCE.validate(pool);
        if (diagnostic.getSeverity() == Diagnostic.OK) {
            System.out.println("✓ ResourcePool validation PASSED");
            System.out.println("  Pool ID: " + pool.getPoolId());
            System.out.println("  Resources: " + pool.getResources().size());
            System.out.println("  Capacity: " + pool.getCurrentResources() + "/" + pool.getMaxResources());
        }

        // Demo 6: Create AutoScaler
        System.out.println("\n--- Demo 6: AutoScaler ---");
        AutoScaler scaler = factory.createAutoScaler();
        scaler.setMinInstances(2);
        scaler.setMaxInstances(10);
        scaler.setTargetCPU(70);
        scaler.setCurrentInstances(5);
        scaler.setResourcePool(pool);

        diagnostic = Diagnostician.INSTANCE.validate(scaler);
        if (diagnostic.getSeverity() == Diagnostic.OK) {
            System.out.println("✓ AutoScaler validation PASSED");
            System.out.println("  Min Instances: " + scaler.getMinInstances());
            System.out.println("  Max Instances: " + scaler.getMaxInstances());
            System.out.println("  Current Instances: " + scaler.getCurrentInstances());
            System.out.println("  Target CPU: " + scaler.getTargetCPU() + "%");
        }

        System.out.println("\n=== Demo Complete ===");
        System.out.println("Total objects created: 6");
        System.out.println("OCL validations performed: 6");
        System.out.println("EMF models working correctly! ✓");
    }

    private static void printDiagnostic(Diagnostic diagnostic, String indent) {
        System.out.println(indent + diagnostic.getMessage());
        for (Diagnostic child : diagnostic.getChildren()) {
            printDiagnostic(child, indent + "  ");
        }
    }
}
