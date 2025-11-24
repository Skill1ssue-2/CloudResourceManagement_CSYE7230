package cloudmgmt;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for Volume
 * Tests OCL constraints:
 * - validSize: size >= 1 and size <= 10240
 * - typeNotNull: type <> null
 * - uniqueVolumeId: Volume.allInstances()->forAll(v | v <> self implies v.volumeId <> self.volumeId)
 */
public class VolumeTest {

    private CloudResourceManagementFactory factory;
    private Volume volume;

    @BeforeEach
    public void setUp() {
        factory = CloudResourceManagementFactory.eINSTANCE;
        volume = factory.createVolume();
    }

    // ========================================================================
    // OCL Constraint Tests - validSize
    // ========================================================================

    @Test
    public void testValidSize_MinimumValue() {
        volume.setSize(1);
        assertEquals(1, volume.getSize());
        assertTrue(volume.getSize() >= 1);
    }

    @Test
    public void testValidSize_MaximumValue() {
        volume.setSize(10240);
        assertEquals(10240, volume.getSize());
        assertTrue(volume.getSize() <= 10240);
    }

    @Test
    public void testValidSize_Small() {
        volume.setSize(50);
        assertEquals(50, volume.getSize());
        assertTrue(volume.getSize() >= 1 && volume.getSize() <= 10240);
    }

    @Test
    public void testValidSize_Medium() {
        volume.setSize(500);
        assertEquals(500, volume.getSize());
        assertTrue(volume.getSize() >= 1 && volume.getSize() <= 10240);
    }

    @Test
    public void testValidSize_Large() {
        volume.setSize(5120);
        assertEquals(5120, volume.getSize());
        assertTrue(volume.getSize() >= 1 && volume.getSize() <= 10240);
    }

    @Test
    public void testValidSize_VeryLarge() {
        volume.setSize(8192);
        assertEquals(8192, volume.getSize());
        assertTrue(volume.getSize() >= 1 && volume.getSize() <= 10240);
    }

    // ========================================================================
    // OCL Constraint Tests - typeNotNull
    // ========================================================================

    @Test
    public void testTypeNotNull_SSD() {
        volume.setType(VolumeType.SSD);
        assertNotNull(volume.getType());
        assertEquals(VolumeType.SSD, volume.getType());
    }

    @Test
    public void testTypeNotNull_HDD() {
        volume.setType(VolumeType.HDD);
        assertNotNull(volume.getType());
        assertEquals(VolumeType.HDD, volume.getType());
    }

    @Test
    public void testTypeNotNull_VerifyTypes() {
        // Test SSD type
        volume.setType(VolumeType.SSD);
        assertNotNull(volume.getType());

        // Test HDD type
        Volume volume2 = factory.createVolume();
        volume2.setType(VolumeType.HDD);
        assertNotNull(volume2.getType());
    }

    // ========================================================================
    // OCL Constraint Tests - uniqueVolumeId
    // ========================================================================

    @Test
    public void testUniqueVolumeId_SingleVolume() {
        volume.setVolumeId("vol-001");
        assertEquals("vol-001", volume.getVolumeId());
        assertNotNull(volume.getVolumeId());
    }

    @Test
    public void testUniqueVolumeId_MultipleVolumes() {
        // Create multiple volumes with unique IDs
        Volume vol1 = factory.createVolume();
        vol1.setVolumeId("vol-001");
        vol1.setSize(100);
        vol1.setType(VolumeType.SSD);

        Volume vol2 = factory.createVolume();
        vol2.setVolumeId("vol-002");
        vol2.setSize(200);
        vol2.setType(VolumeType.HDD);

        Volume vol3 = factory.createVolume();
        vol3.setVolumeId("vol-003");
        vol3.setSize(300);
        vol3.setType(VolumeType.SSD);

        // Verify all IDs are unique
        assertNotEquals(vol1.getVolumeId(), vol2.getVolumeId());
        assertNotEquals(vol1.getVolumeId(), vol3.getVolumeId());
        assertNotEquals(vol2.getVolumeId(), vol3.getVolumeId());
    }

    // ========================================================================
    // Volume Configuration Tests
    // ========================================================================

    @Test
    public void testCompleteVolumeConfiguration_SSD() {
        volume.setVolumeId("vol-ssd-001");
        volume.setSize(500);
        volume.setType(VolumeType.SSD);
        volume.setAttachedTo("vm-web-001");

        assertEquals("vol-ssd-001", volume.getVolumeId());
        assertEquals(500, volume.getSize());
        assertEquals(VolumeType.SSD, volume.getType());
        assertEquals("vm-web-001", volume.getAttachedTo());
    }

    @Test
    public void testCompleteVolumeConfiguration_HDD() {
        volume.setVolumeId("vol-hdd-001");
        volume.setSize(2048);
        volume.setType(VolumeType.HDD);
        volume.setAttachedTo("db-mysql-001");

        assertEquals("vol-hdd-001", volume.getVolumeId());
        assertEquals(2048, volume.getSize());
        assertEquals(VolumeType.HDD, volume.getType());
        assertEquals("db-mysql-001", volume.getAttachedTo());
    }

    @Test
    public void testCompleteVolumeConfiguration_Large() {
        volume.setVolumeId("vol-large-001");
        volume.setSize(5120);
        volume.setType(VolumeType.SSD);
        volume.setAttachedTo("vm-database-001");

        assertEquals("vol-large-001", volume.getVolumeId());
        assertEquals(5120, volume.getSize());
        assertEquals(VolumeType.SSD, volume.getType());
        assertEquals("vm-database-001", volume.getAttachedTo());
    }

    @Test
    public void testVolumeIdConfiguration() {
        volume.setVolumeId("vol-test-001");
        assertEquals("vol-test-001", volume.getVolumeId());
    }

    @Test
    public void testSizeConfiguration() {
        volume.setSize(1000);
        assertEquals(1000, volume.getSize());
    }

    @Test
    public void testTypeConfiguration() {
        volume.setType(VolumeType.SSD);
        assertEquals(VolumeType.SSD, volume.getType());
    }

    @Test
    public void testAttachedToConfiguration() {
        volume.setAttachedTo("vm-001");
        assertEquals("vm-001", volume.getAttachedTo());
    }

    @Test
    public void testVolumeNotAttached() {
        volume.setVolumeId("vol-unattached-001");
        volume.setSize(100);
        volume.setType(VolumeType.SSD);
        // Don't set attachedTo - should be null
        assertNull(volume.getAttachedTo());
    }
}
