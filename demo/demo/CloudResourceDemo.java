package demo;

import cloudmgmt.*;
import cloudmgmt.impl.*;

/**
 * Demo application showcasing the Cloud Resource Management System.
 * Demonstrates the state machine behavior for compute instances.
 */
public class CloudResourceDemo {

    public static void main(String[] args) {
        System.out.println("=================================================");
        System.out.println("Cloud Resource Management System - Demo");
        System.out.println("=================================================\n");

        // Create a compute instance using the factory
        CloudResourceManagementFactory factory = CloudResourceManagementFactory.eINSTANCE;
        ComputeInstance instance = factory.createComputeInstance();

        // Cast to implementation to access state machine methods
        ComputeInstanceImpl impl = (ComputeInstanceImpl) instance;

        // Configure the instance
        instance.setResourceId("vm-001");
        instance.setCpu(4);
        instance.setMemory(8192);
        instance.setOsType("Ubuntu 22.04 LTS");

        System.out.println("Created Compute Instance:");
        System.out.println("  ID: " + instance.getResourceId());
        System.out.println("  CPU: " + instance.getCpu() + " cores");
        System.out.println("  Memory: " + instance.getMemory() + " MB");
        System.out.println("  OS: " + instance.getOsType());
        System.out.println("  Initial State: " + impl.getCurrentStateName());
        System.out.println();

        // Demo 1: Normal lifecycle - PENDING -> RUNNING -> STOPPED -> TERMINATED
        System.out.println("--- Demo 1: Normal Lifecycle ---");
        demoNormalLifecycle(impl);
        System.out.println();

        // Demo 2: Force terminate from running state
        System.out.println("--- Demo 2: Force Terminate ---");
        demoForceTerminate(factory);
        System.out.println();

        // Demo 3: Attempting invalid transition
        System.out.println("--- Demo 3: Invalid Transition ---");
        demoInvalidTransition(factory);
        System.out.println();

        System.out.println("=================================================");
        System.out.println("Demo Complete!");
        System.out.println("=================================================");
    }

    private static void demoNormalLifecycle(ComputeInstanceImpl instance) {
        System.out.println("Current State: " + instance.getCurrentStateName());

        // Provision the instance (PENDING -> RUNNING)
        System.out.println("\nProvisioning instance...");
        instance.provision();
        System.out.println("Current State: " + instance.getCurrentStateName());

        // Stop the instance (RUNNING -> STOPPED)
        System.out.println("\nStopping instance...");
        instance.stop();
        System.out.println("Current State: " + instance.getCurrentStateName());

        // Start the instance again (STOPPED -> RUNNING)
        System.out.println("\nStarting instance...");
        instance.start();
        System.out.println("Current State: " + instance.getCurrentStateName());

        // Stop again
        System.out.println("\nStopping instance...");
        instance.stop();
        System.out.println("Current State: " + instance.getCurrentStateName());

        // Terminate the instance (STOPPED -> TERMINATED)
        System.out.println("\nTerminating instance...");
        instance.terminate();
        System.out.println("Current State: " + instance.getCurrentStateName());
    }

    private static void demoForceTerminate(CloudResourceManagementFactory factory) {
        ComputeInstance instance = factory.createComputeInstance();
        ComputeInstanceImpl impl = (ComputeInstanceImpl) instance;

        instance.setResourceId("vm-002");
        instance.setCpu(2);
        instance.setMemory(4096);
        instance.setOsType("Windows Server 2022");

        System.out.println("Created instance: " + instance.getResourceId());
        System.out.println("Current State: " + impl.getCurrentStateName());

        // Provision
        System.out.println("\nProvisioning instance...");
        impl.provision();
        System.out.println("Current State: " + impl.getCurrentStateName());

        // Force terminate directly from RUNNING
        System.out.println("\nForce terminating instance...");
        impl.forceTerminate();
        System.out.println("Current State: " + impl.getCurrentStateName());
    }

    private static void demoInvalidTransition(CloudResourceManagementFactory factory) {
        ComputeInstance instance = factory.createComputeInstance();
        ComputeInstanceImpl impl = (ComputeInstanceImpl) instance;

        instance.setResourceId("vm-003");
        instance.setCpu(8);
        instance.setMemory(16384);
        instance.setOsType("Red Hat Enterprise Linux 9");

        System.out.println("Created instance: " + instance.getResourceId());
        System.out.println("Current State: " + impl.getCurrentStateName());

        try {
            // Try to stop from PENDING state (invalid transition)
            System.out.println("\nAttempting invalid transition: stop() from PENDING state...");
            impl.stop();
            System.out.println("Current State: " + impl.getCurrentStateName());
        } catch (Exception e) {
            System.out.println("Expected error: " + e.getClass().getSimpleName());
            System.out.println("Message: " + e.getMessage());
            System.out.println("State remained: " + impl.getCurrentStateName());
        }
    }
}
