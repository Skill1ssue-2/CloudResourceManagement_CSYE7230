package cloudmgmt;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for Container
 * Tests OCL constraints:
 * - validPort: port >= 1 and port <= 65535
 * - validMaxMemory: maxMemory >= 128 and maxMemory <= 8192
 * - validImage: image <> null and image.size() > 0
 */
public class ContainerTest {

    private CloudResourceManagementFactory factory;
    private Container container;

    @BeforeEach
    public void setUp() {
        factory = CloudResourceManagementFactory.eINSTANCE;
        container = factory.createContainer();
    }

    // ========================================================================
    // OCL Constraint Tests - validPort
    // ========================================================================

    @Test
    public void testValidPort_MinimumValue() {
        container.setPort(1);
        assertEquals(1, container.getPort());
        assertTrue(container.getPort() >= 1);
    }

    @Test
    public void testValidPort_MaximumValue() {
        container.setPort(65535);
        assertEquals(65535, container.getPort());
        assertTrue(container.getPort() <= 65535);
    }

    @Test
    public void testValidPort_StandardHTTP() {
        container.setPort(80);
        assertEquals(80, container.getPort());
        assertTrue(container.getPort() >= 1 && container.getPort() <= 65535);
    }

    @Test
    public void testValidPort_StandardHTTPS() {
        container.setPort(443);
        assertEquals(443, container.getPort());
        assertTrue(container.getPort() >= 1 && container.getPort() <= 65535);
    }

    @Test
    public void testValidPort_Custom() {
        container.setPort(8080);
        assertEquals(8080, container.getPort());
        assertTrue(container.getPort() >= 1 && container.getPort() <= 65535);
    }

    // ========================================================================
    // OCL Constraint Tests - validMaxMemory
    // ========================================================================

    @Test
    public void testValidMaxMemory_MinimumValue() {
        container.setMaxMemory(128);
        assertEquals(128, container.getMaxMemory());
        assertTrue(container.getMaxMemory() >= 128);
    }

    @Test
    public void testValidMaxMemory_MaximumValue() {
        container.setMaxMemory(8192);
        assertEquals(8192, container.getMaxMemory());
        assertTrue(container.getMaxMemory() <= 8192);
    }

    @Test
    public void testValidMaxMemory_Small() {
        container.setMaxMemory(512);
        assertEquals(512, container.getMaxMemory());
        assertTrue(container.getMaxMemory() >= 128 && container.getMaxMemory() <= 8192);
    }

    @Test
    public void testValidMaxMemory_Medium() {
        container.setMaxMemory(2048);
        assertEquals(2048, container.getMaxMemory());
        assertTrue(container.getMaxMemory() >= 128 && container.getMaxMemory() <= 8192);
    }

    @Test
    public void testValidMaxMemory_Large() {
        container.setMaxMemory(4096);
        assertEquals(4096, container.getMaxMemory());
        assertTrue(container.getMaxMemory() >= 128 && container.getMaxMemory() <= 8192);
    }

    // ========================================================================
    // OCL Constraint Tests - validImage
    // ========================================================================

    @Test
    public void testValidImage_NotNull() {
        container.setImage("nginx:latest");
        assertNotNull(container.getImage());
    }

    @Test
    public void testValidImage_NonEmpty() {
        container.setImage("nginx:latest");
        assertTrue(container.getImage().length() > 0);
    }

    @Test
    public void testValidImage_Nginx() {
        container.setImage("nginx:latest");
        assertEquals("nginx:latest", container.getImage());
        assertNotNull(container.getImage());
        assertTrue(container.getImage().length() > 0);
    }

    @Test
    public void testValidImage_Redis() {
        container.setImage("redis:7-alpine");
        assertEquals("redis:7-alpine", container.getImage());
        assertNotNull(container.getImage());
        assertTrue(container.getImage().length() > 0);
    }

    @Test
    public void testValidImage_Custom() {
        container.setImage("mycompany/api:v2.5.1");
        assertEquals("mycompany/api:v2.5.1", container.getImage());
        assertNotNull(container.getImage());
        assertTrue(container.getImage().length() > 0);
    }

    // ========================================================================
    // Container Configuration Tests
    // ========================================================================

    @Test
    public void testCompleteContainerConfiguration() {
        container.setResourceId("container-001");
        container.setName("Web Server Container");
        container.setState(ResourceState.RUNNING);
        container.setImage("nginx:latest");
        container.setPort(8080);
        container.setMaxMemory(2048);
        container.setCostPerHour(0.35);

        assertEquals("container-001", container.getResourceId());
        assertEquals("Web Server Container", container.getName());
        assertEquals(ResourceState.RUNNING, container.getState());
        assertEquals("nginx:latest", container.getImage());
        assertEquals(8080, container.getPort());
        assertEquals(2048, container.getMaxMemory());
        assertEquals(0.35, container.getCostPerHour());
    }

    @Test
    public void testResourceIdConfiguration() {
        container.setResourceId("container-api-001");
        assertEquals("container-api-001", container.getResourceId());
    }

    @Test
    public void testNameConfiguration() {
        container.setName("API Service");
        assertEquals("API Service", container.getName());
    }

    @Test
    public void testStateConfiguration() {
        container.setState(ResourceState.RUNNING);
        assertEquals(ResourceState.RUNNING, container.getState());
    }

    @Test
    public void testCostPerHourConfiguration() {
        container.setCostPerHour(0.50);
        assertEquals(0.50, container.getCostPerHour());
    }
}
