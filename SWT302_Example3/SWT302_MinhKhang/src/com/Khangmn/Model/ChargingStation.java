package com.Khangmn.Model;

public class ChargingStation {
    private long stationId;
    private String stationName;
    private String address;
    private double latitude;
    private double longitude;
    private String operatingHours;
    private String status; // ACTIVE, INACTIVE, MAINTENANCE
    private String createdAt;
    private String updatedAt;

    // Constructor
    public ChargingStation(long stationId, String stationName, String address,
            double latitude, double longitude, String operatingHours) {
        this.stationId = stationId;
        this.stationName = stationName;
        this.address = address;
        this.latitude = latitude;
        this.longitude = longitude;
        this.operatingHours = operatingHours;
        this.status = "ACTIVE";
        this.createdAt = "2025-09-22";
        this.updatedAt = "2025-09-22";
    }

    // ------------------ 5 Business Methods ------------------

    // 1. Cập nhật trạng thái trạm
    public void updateStatus(String newStatus) {
        if (newStatus == null || newStatus.isEmpty()) {
            System.out.println("Trạng thái không hợp lệ!");
        } else if (newStatus.equalsIgnoreCase("ACTIVE") ||
                newStatus.equalsIgnoreCase("INACTIVE") ||
                newStatus.equalsIgnoreCase("MAINTENANCE")) {
            this.status = newStatus.toUpperCase();
            this.updatedAt = "2025-09-22";
            System.out.println("Trạng thái đã được cập nhật thành: " + this.status);
        } else {
            System.out.println("Trạng thái không tồn tại!");
        }
    }

    // 2. Kiểm tra xem trạm còn hoạt động không
    public boolean isActive() {
        if (this.status == null) {
            return false;
        } else if (this.status.equalsIgnoreCase("ACTIVE")) {
            return true;
        } else {
            return false;
        }
    }

    // 3. Đổi địa chỉ
    public void changeAddress(String newAddress) {
        if (newAddress == null || newAddress.isEmpty()) {
            System.out.println("Địa chỉ mới không hợp lệ!");
        } else if (newAddress.length() < 5) {
            System.out.println("Địa chỉ quá ngắn!");
        } else {
            this.address = newAddress;
            this.updatedAt = "2025-09-22";
            System.out.println("Địa chỉ đã được cập nhật.");
        }
    }

    // 4. Kiểm tra vị trí có hợp lệ không
    public boolean isValidLocation() {
        if (latitude < -90 || latitude > 90) {
            System.out.println("Latitude không hợp lệ: " + latitude);
            return false;
        } else if (longitude < -180 || longitude > 180) {
            System.out.println("Longitude không hợp lệ: " + longitude);
            return false;
        } else {
            return true;
        }
    }

    // 5. Kiểm tra giờ hoạt động
    public boolean isOpenAt(String hour) {
        if (operatingHours == null || operatingHours.isEmpty()) {
            System.out.println("Chưa có giờ hoạt động.");
            return false;
        }

        // Ví dụ operatingHours = "08-20" (từ 8h đến 20h)
        String[] parts = operatingHours.split("-");
        if (parts.length != 2) {
            System.out.println("Giờ hoạt động không hợp lệ!");
            return false;
        }

        try {
            int openHour = Integer.parseInt(parts[0]);
            int closeHour = Integer.parseInt(parts[1]);
            int checkHour = Integer.parseInt(hour);

            if (checkHour < openHour) {
                System.out.println("Chưa mở cửa!");
                return false;
            } else if (checkHour > closeHour) {
                System.out.println("Đã đóng cửa!");
                return false;
            } else {
                System.out.println("Đang mở cửa!");
                return true;
            }
        } catch (NumberFormatException e) {
            System.out.println("Giờ nhập vào không hợp lệ!");
            return false;
        }
    }

    // ------------------ Getter/Setter ------------------

    public long getStationId() {
        return stationId;
    }

    public String getStationName() {
        return stationName;
    }

    public String getAddress() {
        return address;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public String getOperatingHours() {
        return operatingHours;
    }

    public String getStatus() {
        return status;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public void setStationName(String stationName) {
        this.stationName = stationName;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public void setOperatingHours(String operatingHours) {
        this.operatingHours = operatingHours;
    }
}
