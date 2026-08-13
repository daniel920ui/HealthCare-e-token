package com.healthcare.etoken.dto;

import com.healthcare.etoken.model.Doctor;

public class DoctorDTO {
    private Long id;
    private String doctorName;
    private String email;
    private Long departmentId;
    private String departmentName;
    private String departmentCode;
    private String specialization;
    private String roomNumber;
    private double consultationFee;
    private int maxDailyTokens;
    private int avgConsultationMinutes;
    private String availableSchedule;
    private boolean active;

    public DoctorDTO() {}

    public DoctorDTO(Doctor doctor) {
        this.id = doctor.getId();
        if (doctor.getUser() != null) {
            this.doctorName = doctor.getUser().getFullName();
            this.email = doctor.getUser().getEmail();
        }
        if (doctor.getDepartment() != null) {
            this.departmentId = doctor.getDepartment().getId();
            this.departmentName = doctor.getDepartment().getName();
            this.departmentCode = doctor.getDepartment().getCode();
        }
        this.specialization = doctor.getSpecialization();
        this.roomNumber = doctor.getRoomNumber();
        this.consultationFee = doctor.getConsultationFee();
        this.maxDailyTokens = doctor.getMaxDailyTokens();
        this.avgConsultationMinutes = doctor.getAvgConsultationMinutes();
        this.availableSchedule = doctor.getAvailableSchedule();
        this.active = doctor.isActive();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Long getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(Long departmentId) {
        this.departmentId = departmentId;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public String getDepartmentCode() {
        return departmentCode;
    }

    public void setDepartmentCode(String departmentCode) {
        this.departmentCode = departmentCode;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public void setConsultationFee(double consultationFee) {
        this.consultationFee = consultationFee;
    }

    public int getMaxDailyTokens() {
        return maxDailyTokens;
    }

    public void setMaxDailyTokens(int maxDailyTokens) {
        this.maxDailyTokens = maxDailyTokens;
    }

    public int getAvgConsultationMinutes() {
        return avgConsultationMinutes;
    }

    public void setAvgConsultationMinutes(int avgConsultationMinutes) {
        this.avgConsultationMinutes = avgConsultationMinutes;
    }

    public String getAvailableSchedule() {
        return availableSchedule;
    }

    public void setAvailableSchedule(String availableSchedule) {
        this.availableSchedule = availableSchedule;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
