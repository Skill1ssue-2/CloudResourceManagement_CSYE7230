package cloudmgmt;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for Database
 * Tests OCL constraints:
 * - validStorage: storageGB >= 10 and storageGB <= 10000
 * - validConnections: maxConnections >= 1 and maxConnections <= 1000
 * - engineNotNull: engine <> null
 */
public class DatabaseTest {

    private CloudResourceManagementFactory factory;
    private Database database;

    @BeforeEach
    public void setUp() {
        factory = CloudResourceManagementFactory.eINSTANCE;
        database = factory.createDatabase();
    }

    // ========================================================================
    // OCL Constraint Tests - validStorage
    // ========================================================================

    @Test
    public void testValidStorage_MinimumValue() {
        database.setStorageGB(10);
        assertEquals(10, database.getStorageGB());
        assertTrue(database.getStorageGB() >= 10);
    }

    @Test
    public void testValidStorage_MaximumValue() {
        database.setStorageGB(10000);
        assertEquals(10000, database.getStorageGB());
        assertTrue(database.getStorageGB() <= 10000);
    }

    @Test
    public void testValidStorage_Small() {
        database.setStorageGB(50);
        assertEquals(50, database.getStorageGB());
        assertTrue(database.getStorageGB() >= 10 && database.getStorageGB() <= 10000);
    }

    @Test
    public void testValidStorage_Medium() {
        database.setStorageGB(500);
        assertEquals(500, database.getStorageGB());
        assertTrue(database.getStorageGB() >= 10 && database.getStorageGB() <= 10000);
    }

    @Test
    public void testValidStorage_Large() {
        database.setStorageGB(5000);
        assertEquals(5000, database.getStorageGB());
        assertTrue(database.getStorageGB() >= 10 && database.getStorageGB() <= 10000);
    }

    // ========================================================================
    // OCL Constraint Tests - validConnections
    // ========================================================================

    @Test
    public void testValidConnections_MinimumValue() {
        database.setMaxConnections(1);
        assertEquals(1, database.getMaxConnections());
        assertTrue(database.getMaxConnections() >= 1);
    }

    @Test
    public void testValidConnections_MaximumValue() {
        database.setMaxConnections(1000);
        assertEquals(1000, database.getMaxConnections());
        assertTrue(database.getMaxConnections() <= 1000);
    }

    @Test
    public void testValidConnections_Small() {
        database.setMaxConnections(10);
        assertEquals(10, database.getMaxConnections());
        assertTrue(database.getMaxConnections() >= 1 && database.getMaxConnections() <= 1000);
    }

    @Test
    public void testValidConnections_Medium() {
        database.setMaxConnections(100);
        assertEquals(100, database.getMaxConnections());
        assertTrue(database.getMaxConnections() >= 1 && database.getMaxConnections() <= 1000);
    }

    @Test
    public void testValidConnections_Large() {
        database.setMaxConnections(500);
        assertEquals(500, database.getMaxConnections());
        assertTrue(database.getMaxConnections() >= 1 && database.getMaxConnections() <= 1000);
    }

    // ========================================================================
    // OCL Constraint Tests - engineNotNull
    // ========================================================================

    @Test
    public void testEngineNotNull_MySQL() {
        database.setEngine(DatabaseEngine.MYSQL);
        assertNotNull(database.getEngine());
        assertEquals(DatabaseEngine.MYSQL, database.getEngine());
    }

    @Test
    public void testEngineNotNull_Postgres() {
        database.setEngine(DatabaseEngine.POSTGRES);
        assertNotNull(database.getEngine());
        assertEquals(DatabaseEngine.POSTGRES, database.getEngine());
    }

    @Test
    public void testEngineNotNull_MongoDB() {
        database.setEngine(DatabaseEngine.MONGODB);
        assertNotNull(database.getEngine());
        assertEquals(DatabaseEngine.MONGODB, database.getEngine());
    }

    @Test
    public void testEngineNotNull_AllEngines() {
        // Test all available engines
        Database db1 = factory.createDatabase();
        db1.setEngine(DatabaseEngine.MYSQL);
        assertNotNull(db1.getEngine());

        Database db2 = factory.createDatabase();
        db2.setEngine(DatabaseEngine.POSTGRES);
        assertNotNull(db2.getEngine());

        Database db3 = factory.createDatabase();
        db3.setEngine(DatabaseEngine.MONGODB);
        assertNotNull(db3.getEngine());
    }

    // ========================================================================
    // Database Configuration Tests
    // ========================================================================

    @Test
    public void testCompleteDatabaseConfiguration_MySQL() {
        database.setResourceId("db-mysql-001");
        database.setName("Production MySQL");
        database.setState(ResourceState.RUNNING);
        database.setEngine(DatabaseEngine.MYSQL);
        database.setStorageGB(500);
        database.setMaxConnections(200);
        database.setCostPerHour(2.50);

        assertEquals("db-mysql-001", database.getResourceId());
        assertEquals("Production MySQL", database.getName());
        assertEquals(ResourceState.RUNNING, database.getState());
        assertEquals(DatabaseEngine.MYSQL, database.getEngine());
        assertEquals(500, database.getStorageGB());
        assertEquals(200, database.getMaxConnections());
        assertEquals(2.50, database.getCostPerHour());
    }

    @Test
    public void testCompleteDatabaseConfiguration_Postgres() {
        database.setResourceId("db-postgres-001");
        database.setName("Analytics PostgreSQL");
        database.setState(ResourceState.RUNNING);
        database.setEngine(DatabaseEngine.POSTGRES);
        database.setStorageGB(2000);
        database.setMaxConnections(500);
        database.setCostPerHour(4.00);

        assertEquals("db-postgres-001", database.getResourceId());
        assertEquals("Analytics PostgreSQL", database.getName());
        assertEquals(DatabaseEngine.POSTGRES, database.getEngine());
        assertEquals(2000, database.getStorageGB());
        assertEquals(500, database.getMaxConnections());
    }

    @Test
    public void testCompleteDatabaseConfiguration_MongoDB() {
        database.setResourceId("db-mongodb-001");
        database.setName("Document Store");
        database.setState(ResourceState.RUNNING);
        database.setEngine(DatabaseEngine.MONGODB);
        database.setStorageGB(100);
        database.setMaxConnections(150);
        database.setCostPerHour(1.75);

        assertEquals("db-mongodb-001", database.getResourceId());
        assertEquals("Document Store", database.getName());
        assertEquals(DatabaseEngine.MONGODB, database.getEngine());
        assertEquals(100, database.getStorageGB());
        assertEquals(150, database.getMaxConnections());
    }

    @Test
    public void testResourceIdConfiguration() {
        database.setResourceId("db-001");
        assertEquals("db-001", database.getResourceId());
    }

    @Test
    public void testNameConfiguration() {
        database.setName("Main Database");
        assertEquals("Main Database", database.getName());
    }

    @Test
    public void testStateConfiguration() {
        database.setState(ResourceState.RUNNING);
        assertEquals(ResourceState.RUNNING, database.getState());
    }

    @Test
    public void testCostPerHourConfiguration() {
        database.setCostPerHour(3.25);
        assertEquals(3.25, database.getCostPerHour());
    }
}
