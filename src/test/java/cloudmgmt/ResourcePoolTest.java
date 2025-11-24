package cloudmgmt;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for ResourcePool
 * Tests OCL constraints:
 * - resourceLimit: currentResources <= maxResources
 * - nonNegativeResources: currentResources >= 0
 * - budgetPositive: budgetLimit > 0
 * - resourceCountMatch: currentResources = resources->size()
 */
public class ResourcePoolTest {

    private CloudResourceManagementFactory factory;
    private ResourcePool pool;

    @BeforeEach
    public void setUp() {
        factory = CloudResourceManagementFactory.eINSTANCE;
        pool = factory.createResourcePool();
    }

    // ========================================================================
    // OCL Constraint Tests - resourceLimit
    // ========================================================================

    @Test
    public void testResourceLimit_ZeroResources() {
        pool.setMaxResources(10);
        pool.setCurrentResources(0);
        assertTrue(pool.getCurrentResources() <= pool.getMaxResources());
    }

    @Test
    public void testResourceLimit_BelowMaximum() {
        pool.setMaxResources(20);
        pool.setCurrentResources(10);
        assertTrue(pool.getCurrentResources() <= pool.getMaxResources());
    }

    @Test
    public void testResourceLimit_AtMaximum() {
        pool.setMaxResources(15);
        pool.setCurrentResources(15);
        assertTrue(pool.getCurrentResources() <= pool.getMaxResources());
        assertEquals(pool.getCurrentResources(), pool.getMaxResources());
    }

    @Test
    public void testResourceLimit_LargePool() {
        pool.setMaxResources(100);
        pool.setCurrentResources(75);
        assertTrue(pool.getCurrentResources() <= pool.getMaxResources());
    }

    // ========================================================================
    // OCL Constraint Tests - nonNegativeResources
    // ========================================================================

    @Test
    public void testNonNegativeResources_Zero() {
        pool.setCurrentResources(0);
        assertTrue(pool.getCurrentResources() >= 0);
    }

    @Test
    public void testNonNegativeResources_Positive() {
        pool.setCurrentResources(5);
        assertTrue(pool.getCurrentResources() >= 0);
    }

    @Test
    public void testNonNegativeResources_Large() {
        pool.setCurrentResources(50);
        assertTrue(pool.getCurrentResources() >= 0);
    }

    // ========================================================================
    // OCL Constraint Tests - budgetPositive
    // ========================================================================

    @Test
    public void testBudgetPositive_SmallBudget() {
        pool.setBudgetLimit(0.01);
        assertTrue(pool.getBudgetLimit() > 0);
    }

    @Test
    public void testBudgetPositive_MediumBudget() {
        pool.setBudgetLimit(1000.0);
        assertTrue(pool.getBudgetLimit() > 0);
    }

    @Test
    public void testBudgetPositive_LargeBudget() {
        pool.setBudgetLimit(100000.0);
        assertTrue(pool.getBudgetLimit() > 0);
    }

    @Test
    public void testBudgetPositive_TypicalBudget() {
        pool.setBudgetLimit(5000.0);
        assertTrue(pool.getBudgetLimit() > 0);
        assertEquals(5000.0, pool.getBudgetLimit());
    }

    // ========================================================================
    // OCL Constraint Tests - resourceCountMatch
    // ========================================================================

    @Test
    public void testResourceCountMatch_EmptyPool() {
        pool.setCurrentResources(0);
        assertEquals(pool.getCurrentResources(), pool.getResources().size());
    }

    @Test
    public void testResourceCountMatch_WithComputeInstances() {
        ComputeInstance vm1 = factory.createComputeInstance();
        vm1.setResourceId("vm-001");
        vm1.setName("VM 1");
        vm1.setState(ResourceState.RUNNING);
        vm1.setCpu(4);
        vm1.setMemory(8192);
        vm1.setOsType("Ubuntu");
        vm1.setCostPerHour(0.80);

        ComputeInstance vm2 = factory.createComputeInstance();
        vm2.setResourceId("vm-002");
        vm2.setName("VM 2");
        vm2.setState(ResourceState.RUNNING);
        vm2.setCpu(8);
        vm2.setMemory(16384);
        vm2.setOsType("Ubuntu");
        vm2.setCostPerHour(1.20);

        pool.getResources().add(vm1);
        pool.getResources().add(vm2);
        pool.setCurrentResources(pool.getResources().size());

        assertEquals(pool.getCurrentResources(), pool.getResources().size());
        assertEquals(2, pool.getCurrentResources());
    }

    @Test
    public void testResourceCountMatch_MixedResources() {
        ComputeInstance vm = factory.createComputeInstance();
        vm.setResourceId("vm-001");
        vm.setName("VM");
        vm.setState(ResourceState.RUNNING);
        vm.setCpu(4);
        vm.setMemory(8192);
        vm.setOsType("Ubuntu");
        vm.setCostPerHour(0.80);

        Container container = factory.createContainer();
        container.setResourceId("container-001");
        container.setName("Container");
        container.setState(ResourceState.RUNNING);
        container.setImage("nginx:latest");
        container.setPort(80);
        container.setMaxMemory(1024);
        container.setCostPerHour(0.25);

        Database database = factory.createDatabase();
        database.setResourceId("db-001");
        database.setName("Database");
        database.setState(ResourceState.RUNNING);
        database.setEngine(DatabaseEngine.MYSQL);
        database.setStorageGB(100);
        database.setMaxConnections(50);
        database.setCostPerHour(1.50);

        pool.getResources().add(vm);
        pool.getResources().add(container);
        pool.getResources().add(database);
        pool.setCurrentResources(pool.getResources().size());

        assertEquals(pool.getCurrentResources(), pool.getResources().size());
        assertEquals(3, pool.getCurrentResources());
    }

    @Test
    public void testResourceCountMatch_LargePool() {
        for (int i = 0; i < 10; i++) {
            ComputeInstance vm = factory.createComputeInstance();
            vm.setResourceId("vm-" + i);
            vm.setName("VM " + i);
            vm.setState(ResourceState.RUNNING);
            vm.setCpu(4);
            vm.setMemory(8192);
            vm.setOsType("Ubuntu");
            vm.setCostPerHour(0.80);
            pool.getResources().add(vm);
        }

        pool.setCurrentResources(pool.getResources().size());

        assertEquals(pool.getCurrentResources(), pool.getResources().size());
        assertEquals(10, pool.getCurrentResources());
    }

    // ========================================================================
    // ResourcePool Configuration Tests
    // ========================================================================

    @Test
    public void testCompleteResourcePoolConfiguration() {
        pool.setPoolId("pool-prod-001");
        pool.setMaxResources(20);
        pool.setBudgetLimit(10000.0);
        pool.setCurrentResources(0);

        assertEquals("pool-prod-001", pool.getPoolId());
        assertEquals(20, pool.getMaxResources());
        assertEquals(10000.0, pool.getBudgetLimit());
        assertEquals(0, pool.getCurrentResources());
    }

    @Test
    public void testPoolIdConfiguration() {
        pool.setPoolId("pool-test-001");
        assertEquals("pool-test-001", pool.getPoolId());
    }

    @Test
    public void testMaxResourcesConfiguration() {
        pool.setMaxResources(50);
        assertEquals(50, pool.getMaxResources());
    }

    @Test
    public void testBudgetLimitConfiguration() {
        pool.setBudgetLimit(25000.0);
        assertEquals(25000.0, pool.getBudgetLimit());
    }

    @Test
    public void testCurrentResourcesConfiguration() {
        pool.setCurrentResources(15);
        assertEquals(15, pool.getCurrentResources());
    }

    @Test
    public void testAllOCLConstraintsTogether() {
        pool.setPoolId("pool-complete-001");
        pool.setMaxResources(20);
        pool.setBudgetLimit(5000.0);
        pool.setCurrentResources(5);

        // Add 5 resources
        for (int i = 0; i < 5; i++) {
            ComputeInstance vm = factory.createComputeInstance();
            vm.setResourceId("vm-" + i);
            vm.setName("VM " + i);
            vm.setState(ResourceState.RUNNING);
            vm.setCpu(4);
            vm.setMemory(8192);
            vm.setOsType("Ubuntu");
            vm.setCostPerHour(0.80);
            pool.getResources().add(vm);
        }

        // Verify all OCL constraints
        assertTrue(pool.getCurrentResources() <= pool.getMaxResources()); // resourceLimit
        assertTrue(pool.getCurrentResources() >= 0); // nonNegativeResources
        assertTrue(pool.getBudgetLimit() > 0); // budgetPositive
        assertEquals(pool.getCurrentResources(), pool.getResources().size()); // resourceCountMatch
    }
}
