package com.example.swtproject.demo;

public class ChargingStation {
    private long stationId;
    private String stationName;
    private String address;
    private double latitude;
    private double longitude;
    private String operatingHours; // "08-20"
    private String status; // ACTIVE, INACTIVE, MAINTENANCE

    public ChargingStation(long stationId, String stationName, String address,
            double latitude, double longitude, String operatingHours) {
        this.stationId = stationId;
        this.stationName = stationName;
        this.address = address;
        this.latitude = latitude;
        this.longitude = longitude;
        this.operatingHours = operatingHours;
        this.status = "ACTIVE";
    }

    // ---------------- 5 Business Methods ----------------

    // 1. Cập nhật trạng thái
    public boolean updateStatus(String newStatus) {
        if (newStatus == null || newStatus.isEmpty()) {
            return false;
        } else if (newStatus.equalsIgnoreCase("ACTIVE")) {
            this.status = "ACTIVE";
            return true;
        } else if (newStatus.equalsIgnoreCase("INACTIVE")) {
            this.status = "INACTIVE";
            return true;
        } else if (newStatus.equalsIgnoreCase("MAINTENANCE")) {
            this.status = "MAINTENANCE";
            return true;
        } else {
            return false;
        }
    }

    // 2. Kiểm tra hoạt động
    public boolean isActive() {
        if (status == null) {
            return false;
        } else if (status.equals("ACTIVE")) {
            return true;
        } else {
            return false;
        }
    }

    // 3. Đổi địa chỉ
    public String changeAddress(String newAddress) {
        if (newAddress == null) {
            return "Địa chỉ không được null";
        } else if (newAddress.isEmpty()) {
            return "Địa chỉ rỗng";
        } else if (newAddress.length() < 5) {
            return "Địa chỉ quá ngắn";
        } else {
            this.address = newAddress;
            return "Địa chỉ cập nhật thành công";
        }
    }

    // 4. Kiểm tra vị trí
    public boolean isValidLocation() {
        if (latitude < -90 || latitude > 90) {
            return false;
        } else if (longitude < -180 || longitude > 180) {
            return false;
        } else {
            return true;
        }
    }

    // 5. Kiểm tra giờ hoạt động
    public boolean isOpenAt(int hour) {
        if (operatingHours == null || operatingHours.isEmpty()) {
            return false;
        }
        String[] parts = operatingHours.split("-");
        if (parts.length != 2) {
            return false;
        }
        try {
            int openHour = Integer.parseInt(parts[0]);
            int closeHour = Integer.parseInt(parts[1]);

            if (hour < 0 || hour > 23) {
                return false;
            } else if (hour < openHour) {
                return false;
            } else if (hour > closeHour) {
                return false;
            } else {
                return true;
            }
        } catch (NumberFormatException e) {
            return false;
        }
    }

    // Getter
    public String getStatus() {
        return status;
    }

    public String getAddress() {
        return address;
    }
}
