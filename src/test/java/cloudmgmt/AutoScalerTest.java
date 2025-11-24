package cloudmgmt;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for AutoScaler
 * Tests OCL constraints:
 * - validBounds: minInstances >= 1 and minInstances <= maxInstances
 * - maxInstanceLimit: maxInstances <= 100
 * - validTargetCPU: targetCPU >= 10 and targetCPU <= 90
 * - hasResourcePool: resourcePool <> null
 */
public class AutoScalerTest {

    private CloudResourceManagementFactory factory;
    private AutoScaler scaler;
    private ResourcePool pool;

    @BeforeEach
    public void setUp() {
        factory = CloudResourceManagementFactory.eINSTANCE;
        scaler = factory.createAutoScaler();

        // Create a resource pool for testing
        pool = factory.createResourcePool();
        pool.setPoolId("pool-test-001");
        pool.setMaxResources(50);
        pool.setBudgetLimit(5000.0);
        pool.setCurrentResources(0);
    }

    // ========================================================================
    // OCL Constraint Tests - validBounds (minInstances >= 1 and <= maxInstances)
    // ========================================================================

    @Test
    public void testValidBounds_MinimumConfiguration() {
        scaler.setMinInstances(1);
        scaler.setMaxInstances(10);

        assertTrue(scaler.getMinInstances() >= 1);
        assertTrue(scaler.getMinInstances() <= scaler.getMaxInstances());
    }

    @Test
    public void testValidBounds_TypicalConfiguration() {
        scaler.setMinInstances(2);
        scaler.setMaxInstances(10);

        assertTrue(scaler.getMinInstances() >= 1);
        assertTrue(scaler.getMinInstances() <= scaler.getMaxInstances());
    }

    @Test
    public void testValidBounds_LargeConfiguration() {
        scaler.setMinInstances(5);
        scaler.setMaxInstances(50);

        assertTrue(scaler.getMinInstances() >= 1);
        assertTrue(scaler.getMinInstances() <= scaler.getMaxInstances());
    }

    @Test
    public void testValidBounds_EqualMinMax() {
        scaler.setMinInstances(5);
        scaler.setMaxInstances(5);

        assertTrue(scaler.getMinInstances() >= 1);
        assertEquals(scaler.getMinInstances(), scaler.getMaxInstances());
    }

    @Test
    public void testValidBounds_MinIsOne() {
        scaler.setMinInstances(1);
        scaler.setMaxInstances(100);

        assertEquals(1, scaler.getMinInstances());
        assertTrue(scaler.getMinInstances() <= scaler.getMaxInstances());
    }

    // ========================================================================
    // OCL Constraint Tests - maxInstanceLimit (maxInstances <= 100)
    // ========================================================================

    @Test
    public void testMaxInstanceLimit_Small() {
        scaler.setMaxInstances(10);
        assertTrue(scaler.getMaxInstances() <= 100);
    }

    @Test
    public void testMaxInstanceLimit_Medium() {
        scaler.setMaxInstances(50);
        assertTrue(scaler.getMaxInstances() <= 100);
    }

    @Test
    public void testMaxInstanceLimit_AtLimit() {
        scaler.setMaxInstances(100);
        assertTrue(scaler.getMaxInstances() <= 100);
        assertEquals(100, scaler.getMaxInstances());
    }

    @Test
    public void testMaxInstanceLimit_Typical() {
        scaler.setMaxInstances(20);
        assertTrue(scaler.getMaxInstances() <= 100);
    }

    // ========================================================================
    // OCL Constraint Tests - validTargetCPU (targetCPU >= 10 and <= 90)
    // ========================================================================

    @Test
    public void testValidTargetCPU_Minimum() {
        scaler.setTargetCPU(10);
        assertTrue(scaler.getTargetCPU() >= 10);
        assertTrue(scaler.getTargetCPU() <= 90);
    }

    @Test
    public void testValidTargetCPU_Maximum() {
        scaler.setTargetCPU(90);
        assertTrue(scaler.getTargetCPU() >= 10);
        assertTrue(scaler.getTargetCPU() <= 90);
    }

    @Test
    public void testValidTargetCPU_Low() {
        scaler.setTargetCPU(30);
        assertTrue(scaler.getTargetCPU() >= 10 && scaler.getTargetCPU() <= 90);
    }

    @Test
    public void testValidTargetCPU_Medium() {
        scaler.setTargetCPU(50);
        assertTrue(scaler.getTargetCPU() >= 10 && scaler.getTargetCPU() <= 90);
    }

    @Test
    public void testValidTargetCPU_High() {
        scaler.setTargetCPU(70);
        assertTrue(scaler.getTargetCPU() >= 10 && scaler.getTargetCPU() <= 90);
    }

    @Test
    public void testValidTargetCPU_VeryHigh() {
        scaler.setTargetCPU(80);
        assertTrue(scaler.getTargetCPU() >= 10 && scaler.getTargetCPU() <= 90);
    }

    // ========================================================================
    // OCL Constraint Tests - hasResourcePool (resourcePool <> null)
    // ========================================================================

    @Test
    public void testHasResourcePool_NotNull() {
        scaler.setResourcePool(pool);
        assertNotNull(scaler.getResourcePool());
    }

    @Test
    public void testHasResourcePool_ValidPool() {
        scaler.setResourcePool(pool);
        assertNotNull(scaler.getResourcePool());
        assertEquals(pool, scaler.getResourcePool());
    }

    @Test
    public void testHasResourcePool_PoolWithId() {
        scaler.setResourcePool(pool);
        assertNotNull(scaler.getResourcePool());
        assertEquals("pool-test-001", scaler.getResourcePool().getPoolId());
    }

    // ========================================================================
    // AutoScaler Configuration Tests
    // ========================================================================

    @Test
    public void testCompleteAutoScalerConfiguration() {
        scaler.setMinInstances(2);
        scaler.setMaxInstances(10);
        scaler.setTargetCPU(70);
        scaler.setCurrentInstances(5);
        scaler.setResourcePool(pool);

        assertEquals(2, scaler.getMinInstances());
        assertEquals(10, scaler.getMaxInstances());
        assertEquals(70, scaler.getTargetCPU());
        assertEquals(5, scaler.getCurrentInstances());
        assertNotNull(scaler.getResourcePool());
    }

    @Test
    public void testMinInstancesConfiguration() {
        scaler.setMinInstances(3);
        assertEquals(3, scaler.getMinInstances());
    }

    @Test
    public void testMaxInstancesConfiguration() {
        scaler.setMaxInstances(15);
        assertEquals(15, scaler.getMaxInstances());
    }

    @Test
    public void testTargetCPUConfiguration() {
        scaler.setTargetCPU(65);
        assertEquals(65, scaler.getTargetCPU());
    }

    @Test
    public void testCurrentInstancesConfiguration() {
        scaler.setCurrentInstances(8);
        assertEquals(8, scaler.getCurrentInstances());
    }

    @Test
    public void testResourcePoolConfiguration() {
        scaler.setResourcePool(pool);
        assertEquals(pool, scaler.getResourcePool());
    }

    @Test
    public void testCurrentInstancesWithinBounds() {
        scaler.setMinInstances(2);
        scaler.setMaxInstances(10);
        scaler.setCurrentInstances(5);

        assertTrue(scaler.getCurrentInstances() >= scaler.getMinInstances());
        assertTrue(scaler.getCurrentInstances() <= scaler.getMaxInstances());
    }

    @Test
    public void testCurrentInstancesAtMinimum() {
        scaler.setMinInstances(2);
        scaler.setMaxInstances(10);
        scaler.setCurrentInstances(2);

        assertEquals(scaler.getCurrentInstances(), scaler.getMinInstances());
    }

    @Test
    public void testCurrentInstancesAtMaximum() {
        scaler.setMinInstances(2);
        scaler.setMaxInstances(10);
        scaler.setCurrentInstances(10);

        assertEquals(scaler.getCurrentInstances(), scaler.getMaxInstances());
    }

    @Test
    public void testAllOCLConstraintsTogether() {
        scaler.setMinInstances(2);
        scaler.setMaxInstances(20);
        scaler.setTargetCPU(70);
        scaler.setCurrentInstances(10);
        scaler.setResourcePool(pool);

        // Verify all OCL constraints
        assertTrue(scaler.getMinInstances() >= 1); // validBounds (part 1)
        assertTrue(scaler.getMinInstances() <= scaler.getMaxInstances()); // validBounds (part 2)
        assertTrue(scaler.getMaxInstances() <= 100); // maxInstanceLimit
        assertTrue(scaler.getTargetCPU() >= 10 && scaler.getTargetCPU() <= 90); // validTargetCPU
        assertNotNull(scaler.getResourcePool()); // hasResourcePool
    }

    @Test
    public void testAutoScalerWithPopulatedPool() {
        // Add resources to pool
        for (int i = 0; i < 5; i++) {
            ComputeInstance vm = factory.createComputeInstance();
            vm.setResourceId("vm-" + i);
            vm.setName("Scaled VM " + i);
            vm.setState(ResourceState.RUNNING);
            vm.setCpu(4);
            vm.setMemory(8192);
            vm.setOsType("Ubuntu");
            vm.setCostPerHour(0.80);
            pool.getResources().add(vm);
        }
        pool.setCurrentResources(pool.getResources().size());

        scaler.setMinInstances(2);
        scaler.setMaxInstances(10);
        scaler.setTargetCPU(70);
        scaler.setCurrentInstances(5);
        scaler.setResourcePool(pool);

        assertNotNull(scaler.getResourcePool());
        assertEquals(5, scaler.getResourcePool().getResources().size());
        assertEquals(5, scaler.getCurrentInstances());
    }
}
