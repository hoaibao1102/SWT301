package com.example.testng;

import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

public class ChargingStationTest {

    @AfterMethod
    public void logPriority(ITestResult result) {
        int priority = result.getMethod().getPriority();
        String methodName = result.getMethod().getMethodName();
        System.out.println(
                "END " + methodName + " | Priority: " + priority + " | Thread: " + Thread.currentThread().getName());
    }

    // Test updateStatus
    @Test(priority = 1, groups = "status")
    public void testUpdateStatusValid() {
        ChargingStation station = new ChargingStation(1, "Station A", "123 Street", 10.5, 106.7, "08-20");
        System.out.println(
                "RUN " + Thread.currentThread().getName() +
                        " | " + new Object() {
                        }.getClass().getEnclosingMethod().getName() +
                        " | Priority: " +
                        org.testng.Reporter.getCurrentTestResult().getMethod().getPriority() +
                        " | Groups: " +
                        java.util.Arrays.toString(org.testng.Reporter.getCurrentTestResult().getMethod().getGroups()));
        Assert.assertTrue(station.updateStatus("INACTIVE"));
        Assert.assertEquals(station.getStatus(), "INACTIVE");
    }

    @Test(priority = 2, groups = "status")
    public void testUpdateStatusInvalid() {
        ChargingStation station = new ChargingStation(1, "Station A", "123 Street", 10.5, 106.7, "08-20");
        System.out.println(
                "RUN " + Thread.currentThread().getName() +
                        " | " + new Object() {
                        }.getClass().getEnclosingMethod().getName() +
                        " | Priority: " +
                        org.testng.Reporter.getCurrentTestResult().getMethod().getPriority() +
                        " | Groups: " +
                        java.util.Arrays.toString(org.testng.Reporter.getCurrentTestResult().getMethod().getGroups()));
        Assert.assertFalse(station.updateStatus("UNKNOWN"));
        Assert.assertEquals(station.getStatus(), "ACTIVE");
    }

    // Test isActive
    @Test(priority = 3, dependsOnMethods = "testUpdateStatusValid", groups = "status")
    public void testIsActiveTrue() {
        ChargingStation station = new ChargingStation(1, "Station A", "123 Street", 10.5, 106.7, "08-20");
        System.out.println(
                "RUN " + Thread.currentThread().getName() +
                        " | " + new Object() {
                        }.getClass().getEnclosingMethod().getName() +
                        " | Priority: " +
                        org.testng.Reporter.getCurrentTestResult().getMethod().getPriority() +
                        " | Groups: " +
                        java.util.Arrays.toString(org.testng.Reporter.getCurrentTestResult().getMethod().getGroups()));
        station.updateStatus("ACTIVE");
        Assert.assertTrue(station.isActive());
    }

    @Test(priority = 4, dependsOnMethods = "testUpdateStatusValid", groups = "status")
    public void testIsActiveFalse() {
        ChargingStation station = new ChargingStation(1, "Station A", "123 Street", 10.5, 106.7, "08-20");
        System.out.println(
                "RUN " + Thread.currentThread().getName() +
                        " | " + new Object() {
                        }.getClass().getEnclosingMethod().getName() +
                        " | Priority: " +
                        org.testng.Reporter.getCurrentTestResult().getMethod().getPriority() +
                        " | Groups: " +
                        java.util.Arrays.toString(org.testng.Reporter.getCurrentTestResult().getMethod().getGroups()));
        station.updateStatus("INACTIVE");
        Assert.assertFalse(station.isActive());
    }

    // Test changeAddress
    @Test(priority = 1, groups = "address")
    public void testChangeAddressSuccess() {
        ChargingStation station = new ChargingStation(1, "Station A", "123 Street", 10.5, 106.7, "08-20");
        System.out.println(
                "RUN " + Thread.currentThread().getName() +
                        " | " + new Object() {
                        }.getClass().getEnclosingMethod().getName() +
                        " | Priority: " +
                        org.testng.Reporter.getCurrentTestResult().getMethod().getPriority() +
                        " | Groups: " +
                        java.util.Arrays.toString(org.testng.Reporter.getCurrentTestResult().getMethod().getGroups()));
        String result = station.changeAddress("456 New Street");
        Assert.assertEquals(result, "Địa chỉ cập nhật thành công");
        Assert.assertEquals(station.getAddress(), "456 New Street");
    }

    @Test(priority = 2, groups = "address")
    public void testChangeAddressTooShort() {
        ChargingStation station = new ChargingStation(1, "Station A", "123 Street", 10.5, 106.7, "08-20");
        System.out.println(
                "RUN " + Thread.currentThread().getName() +
                        " | " + new Object() {
                        }.getClass().getEnclosingMethod().getName() +
                        " | Priority: " +
                        org.testng.Reporter.getCurrentTestResult().getMethod().getPriority() +
                        " | Groups: " +
                        java.util.Arrays.toString(org.testng.Reporter.getCurrentTestResult().getMethod().getGroups()));
        String result = station.changeAddress("123");
        Assert.assertEquals(result, "Địa chỉ quá ngắn");
    }

    @Test(priority = 3, groups = "address")
    public void testChangeAddressNull() {
        ChargingStation station = new ChargingStation(1, "Station A", "123 Street", 10.5, 106.7, "08-20");
        System.out.println(
                "RUN " + Thread.currentThread().getName() +
                        " | " + new Object() {
                        }.getClass().getEnclosingMethod().getName() +
                        " | Priority: " +
                        org.testng.Reporter.getCurrentTestResult().getMethod().getPriority() +
                        " | Groups: " +
                        java.util.Arrays.toString(org.testng.Reporter.getCurrentTestResult().getMethod().getGroups()));
        String result = station.changeAddress(null);
        Assert.assertEquals(result, "Địa chỉ không được null");
    }

    // Test isValidLocation
    @Test(priority = 1, groups = "location")
    public void testValidLocation() {
        ChargingStation station = new ChargingStation(1, "Station A", "123 Street", 10.5, 106.7, "08-20");
        System.out.println(
                "RUN " + Thread.currentThread().getName() +
                        " | " + new Object() {
                        }.getClass().getEnclosingMethod().getName() +
                        " | Priority: " +
                        org.testng.Reporter.getCurrentTestResult().getMethod().getPriority() +
                        " | Groups: " +
                        java.util.Arrays.toString(org.testng.Reporter.getCurrentTestResult().getMethod().getGroups()));
        Assert.assertTrue(station.isValidLocation());
    }

    @Test(priority = 2, groups = "location")
    public void testInvalidLatitude() {
        ChargingStation station = new ChargingStation(2, "Station B", "789 Street", 200, 106, "08-20");
        System.out.println(
                "RUN " + Thread.currentThread().getName() +
                        " | " + new Object() {
                        }.getClass().getEnclosingMethod().getName() +
                        " | Priority: " +
                        org.testng.Reporter.getCurrentTestResult().getMethod().getPriority() +
                        " | Groups: " +
                        java.util.Arrays.toString(org.testng.Reporter.getCurrentTestResult().getMethod().getGroups()));
        Assert.assertFalse(station.isValidLocation());
    }

    @Test(priority = 3, groups = "location")
    public void testInvalidLongitude() {
        ChargingStation station = new ChargingStation(3, "Station C", "789 Street", 10, 300, "08-20");
        System.out.println(
                "RUN " + Thread.currentThread().getName() +
                        " | " + new Object() {
                        }.getClass().getEnclosingMethod().getName() +
                        " | Priority: " +
                        org.testng.Reporter.getCurrentTestResult().getMethod().getPriority() +
                        " | Groups: " +
                        java.util.Arrays.toString(org.testng.Reporter.getCurrentTestResult().getMethod().getGroups()));
        Assert.assertFalse(station.isValidLocation());
    }

    // Test isOpenAt
    @Test(priority = 1, groups = "openhour")
    public void testIsOpenAtInsideHours() {
        ChargingStation station = new ChargingStation(1, "Station A", "123 Street", 10.5, 106.7, "08-20");
        System.out.println(
                "RUN " + Thread.currentThread().getName() +
                        " | " + new Object() {
                        }.getClass().getEnclosingMethod().getName() +
                        " | Priority: " +
                        org.testng.Reporter.getCurrentTestResult().getMethod().getPriority() +
                        " | Groups: " +
                        java.util.Arrays.toString(org.testng.Reporter.getCurrentTestResult().getMethod().getGroups()));
        Assert.assertTrue(station.isOpenAt(10)); // trong khoảng 08-20
    }

    @Test(priority = 2, groups = "openhour")
    public void testIsOpenAtBeforeOpen() {
        ChargingStation station = new ChargingStation(1, "Station A", "123 Street", 10.5, 106.7, "08-20");
        System.out.println(
                "RUN " + Thread.currentThread().getName() +
                        " | " + new Object() {
                        }.getClass().getEnclosingMethod().getName() +
                        " | Priority: " +
                        org.testng.Reporter.getCurrentTestResult().getMethod().getPriority() +
                        " | Groups: " +
                        java.util.Arrays.toString(org.testng.Reporter.getCurrentTestResult().getMethod().getGroups()));
        Assert.assertFalse(station.isOpenAt(7));
    }

    @Test(priority = 3, groups = "openhour")
    public void testIsOpenAtAfterClose() {
        ChargingStation station = new ChargingStation(1, "Station A", "123 Street", 10.5, 106.7, "08-20");
        System.out.println(
                "RUN " + Thread.currentThread().getName() +
                        " | " + new Object() {
                        }.getClass().getEnclosingMethod().getName() +
                        " | Priority: " +
                        org.testng.Reporter.getCurrentTestResult().getMethod().getPriority() +
                        " | Groups: " +
                        java.util.Arrays.toString(org.testng.Reporter.getCurrentTestResult().getMethod().getGroups()));
        Assert.assertFalse(station.isOpenAt(21));
    }

    @Test(priority = 4, groups = "openhour")
    public void testIsOpenAtInvalidFormat() {
        ChargingStation station = new ChargingStation(4, "Station D", "No Street", 10, 106, "abc");
        System.out.println(
                "RUN " + Thread.currentThread().getName() +
                        " | " + new Object() {
                        }.getClass().getEnclosingMethod().getName() +
                        " | Priority: " +
                        org.testng.Reporter.getCurrentTestResult().getMethod().getPriority() +
                        " | Groups: " +
                        java.util.Arrays.toString(org.testng.Reporter.getCurrentTestResult().getMethod().getGroups()));
        Assert.assertFalse(station.isOpenAt(10));
    }
}
