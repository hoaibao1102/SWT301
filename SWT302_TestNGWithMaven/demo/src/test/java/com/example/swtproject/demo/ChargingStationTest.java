package com.example.swtproject.demo;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ChargingStationTest {

    private ChargingStation station;

    @BeforeMethod
    public void setup() {
        station = new ChargingStation(1, "Station A", "123 Street", 10.5, 106.7, "08-20");
    }

    // Test updateStatus
    @Test
    public void testUpdateStatusValid() {
        Assert.assertTrue(station.updateStatus("INACTIVE"));
        Assert.assertEquals(station.getStatus(), "INACTIVE");
    }

    @Test
    public void testUpdateStatusInvalid() {
        Assert.assertFalse(station.updateStatus("UNKNOWN"));
        Assert.assertEquals(station.getStatus(), "ACTIVE");
    }

    // Test isActive
    @Test
    public void testIsActiveTrue() {
        station.updateStatus("ACTIVE");
        Assert.assertTrue(station.isActive());
    }

    @Test
    public void testIsActiveFalse() {
        station.updateStatus("INACTIVE");
        Assert.assertFalse(station.isActive());
    }

    // Test changeAddress
    @Test
    public void testChangeAddressSuccess() {
        String result = station.changeAddress("456 New Street");
        Assert.assertEquals(result, "Địa chỉ cập nhật thành công");
        Assert.assertEquals(station.getAddress(), "456 New Street");
    }

    @Test
    public void testChangeAddressTooShort() {
        String result = station.changeAddress("123");
        Assert.assertEquals(result, "Địa chỉ quá ngắn");
    }

    @Test
    public void testChangeAddressNull() {
        String result = station.changeAddress(null);
        Assert.assertEquals(result, "Địa chỉ không được null");
    }

    // Test isValidLocation
    @Test
    public void testValidLocation() {
        Assert.assertTrue(station.isValidLocation());
    }

    @Test
    public void testInvalidLatitude() {
        station = new ChargingStation(2, "Station B", "789 Street", 200, 106, "08-20");
        Assert.assertFalse(station.isValidLocation());
    }

    @Test
    public void testInvalidLongitude() {
        station = new ChargingStation(3, "Station C", "789 Street", 10, 300, "08-20");
        Assert.assertFalse(station.isValidLocation());
    }

    // Test isOpenAt
    @Test
    public void testIsOpenAtInsideHours() {
        Assert.assertTrue(station.isOpenAt(10)); // trong khoảng 08-20
    }

    @Test
    public void testIsOpenAtBeforeOpen() {
        Assert.assertFalse(station.isOpenAt(7));
    }

    @Test
    public void testIsOpenAtAfterClose() {
        Assert.assertFalse(station.isOpenAt(21));
    }

    @Test
    public void testIsOpenAtInvalidFormat() {
        station = new ChargingStation(4, "Station D", "No Street", 10, 106, "abc");
        Assert.assertFalse(station.isOpenAt(10));
    }
}
