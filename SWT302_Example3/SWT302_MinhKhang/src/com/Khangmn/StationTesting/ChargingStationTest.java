package com.Khangmn.StationTesting;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import com.Khangmn.Model.ChargingStation;

class ChargingStationTest {
    private ChargingStation station;

    @BeforeEach
    void setUp() {
        station = new ChargingStation(1, "Station A", "123 Main St", 45.0, 90.0, "08-20");
    }

    // ----------- Test updateStatus -----------
    @Test
    void testUpdateStatusValidActive() {
        station.updateStatus("ACTIVE");
        assertEquals("ACTIVE", station.getStatus());
    }

    @Test
    void testUpdateStatusValidInactive() {
        station.updateStatus("INACTIVE");
        assertEquals("INACTIVE", station.getStatus());
    }

    @Test
    void testUpdateStatusValidMaintenance() {
        station.updateStatus("MAINTENANCE");
        assertEquals("MAINTENANCE", station.getStatus());
    }

    @Test
    void testUpdateStatusValidLowerCase() {
        station.updateStatus("inactive");
        assertEquals("INACTIVE", station.getStatus());
    }

    @Test
    void testUpdateStatusInvalid() {
        station.updateStatus("UNKNOWN");
        assertEquals("ACTIVE", station.getStatus());
    }

    @Test
    void testUpdateStatusNull() {
        station.updateStatus(null);
        assertEquals("ACTIVE", station.getStatus());
    }

    @Test
    void testUpdateStatusEmpty() {
        station.updateStatus("");
        assertEquals("ACTIVE", station.getStatus());
    }

    // ----------- Test isActive -----------
    @Test
    void testIsActiveTrue() {
        station.updateStatus("ACTIVE");
        assertTrue(station.isActive());
    }

    @Test
    void testIsActiveFalseInactive() {
        station.updateStatus("INACTIVE");
        assertFalse(station.isActive());
    }

    @Test
    void testIsActiveFalseMaintenance() {
        station.updateStatus("MAINTENANCE");
        assertFalse(station.isActive());
    }

    @Test
    void testIsActiveNullStatus() {
        // set status to null via reflection (not recommended in prod, but for test)
        try {
            java.lang.reflect.Field f = station.getClass().getDeclaredField("status");
            f.setAccessible(true);
            f.set(station, null);
            assertFalse(station.isActive());
        } catch (Exception e) {
            fail("Reflection failed");
        }
    }

    // ----------- Test changeAddress -----------
    @Test
    void testChangeAddressValid() {
        station.changeAddress("456 Elm St");
        assertEquals("456 Elm St", station.getAddress());
    }

    @Test
    void testChangeAddressInvalidShort() {
        station.changeAddress("123");
        assertEquals("123 Main St", station.getAddress());
    }

    @Test
    void testChangeAddressNull() {
        station.changeAddress(null);
        assertEquals("123 Main St", station.getAddress());
    }

    @Test
    void testChangeAddressEmpty() {
        station.changeAddress("");
        assertEquals("123 Main St", station.getAddress());
    }

    @Test
    void testChangeAddressLength5() {
        station.changeAddress("12345");
        assertEquals("12345", station.getAddress());
    }

    // ----------- Test isValidLocation -----------
    @Test
    void testValidLocation() {
        assertTrue(station.isValidLocation());
    }

    @Test
    void testInvalidLatitudeHigh() {
        station.setLatitude(95.0);
        assertFalse(station.isValidLocation());
    }

    @Test
    void testInvalidLatitudeLow() {
        station.setLatitude(-95.0);
        assertFalse(station.isValidLocation());
    }

    @Test
    void testInvalidLongitudeHigh() {
        station.setLongitude(185.0);
        assertFalse(station.isValidLocation());
    }

    @Test
    void testInvalidLongitudeLow() {
        station.setLongitude(-185.0);
        assertFalse(station.isValidLocation());
    }

    @Test
    void testValidLatitudeEdge() {
        station.setLatitude(90.0);
        assertTrue(station.isValidLocation());
        station.setLatitude(-90.0);
        assertTrue(station.isValidLocation());
    }

    @Test
    void testValidLongitudeEdge() {
        station.setLongitude(180.0);
        assertTrue(station.isValidLocation());
        station.setLongitude(-180.0);
        assertTrue(station.isValidLocation());
    }

    // ----------- Test isOpenAt -----------
    @Test
    void testIsOpenAtValidOpen() {
        assertTrue(station.isOpenAt("08"));
        assertTrue(station.isOpenAt("15"));
        assertTrue(station.isOpenAt("20"));
    }

    @Test
    void testIsOpenAtBefore() {
        assertFalse(station.isOpenAt("07"));
    }

    @Test
    void testIsOpenAtAfter() {
        assertFalse(station.isOpenAt("21"));
    }

    @Test
    void testIsOpenAtInvalidHour() {
        assertFalse(station.isOpenAt("abc"));
    }

    @Test
    void testIsOpenAtNullHour() {
        assertFalse(station.isOpenAt(null));
    }

    @Test
    void testIsOpenAtEmptyHour() {
        assertFalse(station.isOpenAt(""));
    }

    @Test
    void testIsOpenWithInvalidOperatingHoursFormat() {
        station.setOperatingHours("08/20");
        assertFalse(station.isOpenAt("09"));
    }

    @Test
    void testIsOpenWithOpenHourGreaterThanCloseHour() {
        station.setOperatingHours("20-08");
        assertFalse(station.isOpenAt("09"));
    }

    @Test
    void testIsOpenWithEmptyOperatingHours() {
        station.setOperatingHours("");
        assertFalse(station.isOpenAt("09"));
    }

    @Test
    void testIsOpenWithNullOperatingHours() {
        station.setOperatingHours(null);
        assertFalse(station.isOpenAt("09"));
    }

    @Test
    void testIsOpenAtEdgeOpenHour() {
        assertTrue(station.isOpenAt("08"));
    }

    @Test
    void testIsOpenAtEdgeCloseHour() {
        assertTrue(station.isOpenAt("20"));
    }
}
