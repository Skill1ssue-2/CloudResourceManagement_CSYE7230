package cloudmgmt;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import cloudmgmt.impl.ComputeInstanceImpl;

/**
 * Unit tests for ComputeInstance
 * Tests OCL constraints and business logic
 */
public class ComputeInstanceTest {

    private CloudResourceManagementFactory factory;
    private ComputeInstance instance;

    @BeforeEach
    public void setUp() {
        factory = CloudResourceManagementFactory.eINSTANCE;
        instance = factory.createComputeInstance();
    }

    // ========================================================================
    // OCL Constraint Tests - ComputeInstance
    // ========================================================================

    @Test
    public void testValidCPU_MinimumValue() {
        instance.setCpu(1);
        assertEquals(1, instance.getCpu());
    }

    @Test
    public void testValidCPU_MaximumValue() {
        instance.setCpu(96);
        assertEquals(96, instance.getCpu());
    }

    @Test
    public void testValidCPU_MiddleValue() {
        instance.setCpu(8);
        assertEquals(8, instance.getCpu());
    }

    @Test
    public void testValidMemory_Minimum() {
        instance.setMemory(512);
        assertEquals(512, instance.getMemory());
    }

    @Test
    public void testValidMemory_DivisibleBy512() {
        instance.setMemory(8192);
        assertEquals(8192, instance.getMemory());
        assertTrue(instance.getMemory() % 512 == 0);
    }

    @Test
    public void testValidMemory_LargeValue() {
        instance.setMemory(32768);
        assertEquals(32768, instance.getMemory());
        assertTrue(instance.getMemory() % 512 == 0);
    }

    @Test
    public void testValidCostPerHour_Zero() {
        instance.setCostPerHour(0.0);
        assertEquals(0.0, instance.getCostPerHour());
    }

    @Test
    public void testValidCostPerHour_PositiveValue() {
        instance.setCostPerHour(1.25);
        assertEquals(1.25, instance.getCostPerHour());
    }

    @Test
    public void testStateNotNull() {
        instance.setState(ResourceState.PENDING);
        assertNotNull(instance.getState());
    }

    @Test
    public void testValidResourceId() {
        instance.setResourceId("vm-001");
        assertNotNull(instance.getResourceId());
        assertTrue(instance.getResourceId().length() > 0);
    }

    @Test
    public void testMaxVolumes_LessThanEight() {
        for (int i = 0; i < 5; i++) {
            Volume vol = factory.createVolume();
            vol.setVolumeId("vol-" + i);
            vol.setSize(100);
            vol.setType(VolumeType.SSD);
            instance.getVolumes().add(vol);
        }

        assertTrue(instance.getVolumes().size() <= 8);
    }

    @Test
    public void testMaxVolumes_ExactlyEight() {
        for (int i = 0; i < 8; i++) {
            Volume vol = factory.createVolume();
            vol.setVolumeId("vol-" + i);
            vol.setSize(100);
            vol.setType(VolumeType.SSD);
            instance.getVolumes().add(vol);
        }

        assertEquals(8, instance.getVolumes().size());
    }

    @Test
    public void testRunningRequiresResources() {
        ComputeInstanceImpl impl = (ComputeInstanceImpl) instance;
        instance.setResourceId("vm-test");
        instance.setState(ResourceState.PENDING);
        instance.setCpu(4);
        instance.setMemory(8192);

        impl.provision();  // Transition to RUNNING

        // OCL: state = RUNNING implies (cpu > 0 and memory > 0)
        assertTrue(impl.getCurrentStateName().contains("RUNNING"));
        assertTrue(instance.getCpu() > 0);
        assertTrue(instance.getMemory() > 0);
    }

    @Test
    public void testTerminatedNoVolumes() {
        ComputeInstanceImpl impl = (ComputeInstanceImpl) instance;
        instance.setResourceId("vm-test");
        instance.setState(ResourceState.PENDING);
        instance.setCpu(4);
        instance.setMemory(8192);

        impl.provision();   // PENDING -> RUNNING
        impl.stop();        // RUNNING -> STOPPED
        impl.terminate();   // STOPPED -> TERMINATED

        // OCL: state = TERMINATED implies volumes->isEmpty()
        assertTrue(impl.getCurrentStateName().contains("TERMINATED"));
        assertTrue(instance.getVolumes().isEmpty());
    }

    // ========================================================================
    // Business Logic Tests
    // ========================================================================

    @Test
    public void testResourcesAvailable_WhenCPUAndMemorySet() {
        ComputeInstanceImpl impl = (ComputeInstanceImpl) instance;
        instance.setCpu(4);
        instance.setMemory(8192);

        assertTrue(impl.resourcesAvailable());
    }

    @Test
    public void testResourcesAvailable_WhenNoCPU() {
        ComputeInstanceImpl impl = (ComputeInstanceImpl) instance;
        instance.setCpu(0);
        instance.setMemory(8192);

        assertFalse(impl.resourcesAvailable());
    }

    @Test
    public void testResourcesAvailable_WhenNoMemory() {
        ComputeInstanceImpl impl = (ComputeInstanceImpl) instance;
        instance.setCpu(4);
        instance.setMemory(0);

        assertFalse(impl.resourcesAvailable());
    }

    @Test
    public void testNetworkAttached_AlwaysTrue() {
        ComputeInstanceImpl impl = (ComputeInstanceImpl) instance;
        assertTrue(impl.networkAttached());
    }

    @Test
    public void testNoActiveVolumes_WhenEmpty() {
        ComputeInstanceImpl impl = (ComputeInstanceImpl) instance;
        assertTrue(impl.noActiveVolumes());
    }

    @Test
    public void testNoActiveVolumes_WhenVolumeAttached() {
        ComputeInstanceImpl impl = (ComputeInstanceImpl) instance;

        Volume volume = factory.createVolume();
        volume.setVolumeId("vol-001");
        volume.setSize(100);
        volume.setType(VolumeType.SSD);

        instance.getVolumes().add(volume);

        assertFalse(impl.noActiveVolumes());
    }

    // ========================================================================
    // State Machine Integration Tests
    // ========================================================================

    @Test
    public void testProvision_TransitionsToPending() {
        ComputeInstanceImpl impl = (ComputeInstanceImpl) instance;
        instance.setResourceId("vm-test");
        instance.setState(ResourceState.PENDING);
        instance.setCpu(4);
        instance.setMemory(8192);

        String initialState = impl.getCurrentStateName();
        assertTrue(initialState.contains("PENDING"));
    }

    @Test
    public void testProvision_TransitionsToRunning() {
        ComputeInstanceImpl impl = (ComputeInstanceImpl) instance;
        instance.setResourceId("vm-test");
        instance.setState(ResourceState.PENDING);
        instance.setCpu(4);
        instance.setMemory(8192);

        impl.provision();

        String currentState = impl.getCurrentStateName();
        assertTrue(currentState.contains("RUNNING"));
    }

    @Test
    public void testStopTransition() {
        ComputeInstanceImpl impl = (ComputeInstanceImpl) instance;
        instance.setResourceId("vm-test");
        instance.setState(ResourceState.PENDING);
        instance.setCpu(4);
        instance.setMemory(8192);

        impl.provision();  // PENDING -> RUNNING
        impl.stop();       // RUNNING -> STOPPED

        String currentState = impl.getCurrentStateName();
        assertTrue(currentState.contains("STOPPED"));
    }

    @Test
    public void testStartTransition() {
        ComputeInstanceImpl impl = (ComputeInstanceImpl) instance;
        instance.setResourceId("vm-test");
        instance.setState(ResourceState.PENDING);
        instance.setCpu(4);
        instance.setMemory(8192);

        impl.provision();  // PENDING -> RUNNING
        impl.stop();       // RUNNING -> STOPPED
        impl.start();      // STOPPED -> RUNNING

        String currentState = impl.getCurrentStateName();
        assertTrue(currentState.contains("RUNNING"));
    }

    @Test
    public void testTerminateTransition() {
        ComputeInstanceImpl impl = (ComputeInstanceImpl) instance;
        instance.setResourceId("vm-test");
        instance.setState(ResourceState.PENDING);
        instance.setCpu(4);
        instance.setMemory(8192);

        impl.provision();   // PENDING -> RUNNING
        impl.stop();        // RUNNING -> STOPPED
        impl.terminate();   // STOPPED -> TERMINATED

        String currentState = impl.getCurrentStateName();
        assertTrue(currentState.contains("TERMINATED"));
    }

    @Test
    public void testForceTerminateFromRunning() {
        ComputeInstanceImpl impl = (ComputeInstanceImpl) instance;
        instance.setResourceId("vm-test");
        instance.setState(ResourceState.PENDING);
        instance.setCpu(4);
        instance.setMemory(8192);

        impl.provision();        // PENDING -> RUNNING
        impl.forceTerminate();   // RUNNING -> TERMINATED

        String currentState = impl.getCurrentStateName();
        assertTrue(currentState.contains("TERMINATED"));
    }

    @Test
    public void testMultipleStateTransitions() {
        ComputeInstanceImpl impl = (ComputeInstanceImpl) instance;
        instance.setResourceId("vm-test");
        instance.setState(ResourceState.PENDING);
        instance.setCpu(4);
        instance.setMemory(8192);

        // Full lifecycle test
        impl.provision();   // PENDING -> RUNNING
        assertTrue(impl.getCurrentStateName().contains("RUNNING"));

        impl.stop();        // RUNNING -> STOPPED
        assertTrue(impl.getCurrentStateName().contains("STOPPED"));

        impl.start();       // STOPPED -> RUNNING
        assertTrue(impl.getCurrentStateName().contains("RUNNING"));

        impl.stop();        // RUNNING -> STOPPED
        assertTrue(impl.getCurrentStateName().contains("STOPPED"));

        impl.terminate();   // STOPPED -> TERMINATED
        assertTrue(impl.getCurrentStateName().contains("TERMINATED"));
    }

    // ========================================================================
    // Resource Management Tests
    // ========================================================================

    @Test
    public void testOSTypeConfiguration() {
        instance.setOsType("Ubuntu 22.04 LTS");
        assertEquals("Ubuntu 22.04 LTS", instance.getOsType());
    }

    @Test
    public void testNameConfiguration() {
        instance.setName("Production Web Server");
        assertEquals("Production Web Server", instance.getName());
    }
}
