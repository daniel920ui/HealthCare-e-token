package com.healthcare.etoken.dto;

import java.util.List;

public class DoctorQueueSummaryDTO {
    private Long doctorId;
    private String doctorName;
    private String departmentName;
    private String roomNumber;
    private String currentTokenNumber;
    private int totalBookedToday;
    private int totalCompletedToday;
    private List<String> upcomingTokens;

    public DoctorQueueSummaryDTO() {}

    public Long getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(Long doctorId) {
        this.doctorId = doctorId;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public String getCurrentTokenNumber() {
        return currentTokenNumber;
    }

    public void setCurrentTokenNumber(String currentTokenNumber) {
        this.currentTokenNumber = currentTokenNumber;
    }

    public int getTotalBookedToday() {
        return totalBookedToday;
    }

    public void setTotalBookedToday(int totalBookedToday) {
        this.totalBookedToday = totalBookedToday;
    }

    public int getTotalCompletedToday() {
        return totalCompletedToday;
    }

    public void setTotalCompletedToday(int totalCompletedToday) {
        this.totalCompletedToday = totalCompletedToday;
    }

    public List<String> getUpcomingTokens() {
        return upcomingTokens;
    }

    public void setUpcomingTokens(List<String> upcomingTokens) {
        this.upcomingTokens = upcomingTokens;
    }
}
