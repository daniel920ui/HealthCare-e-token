package com.healthcare.etoken.model;

import com.healthcare.etoken.security.UserEntity;
import jakarta.persistence.*;

@Entity
@Table(name = "doctor")
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private UserEntity user;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "department_id", nullable = false)
    private Department department;

    @Column(nullable = false, length = 100)
    private String specialization;

    @Column(nullable = false, length = 20)
    private String roomNumber;

    @Column(nullable = false)
    private double consultationFee = 50.0;

    @Column(nullable = false)
    private int maxDailyTokens = 30;

    @Column(nullable = false)
    private int avgConsultationMinutes = 15;

    @Column(length = 100)
    private String availableSchedule = "Mon-Fri (09:00 AM - 05:00 PM)";

    @Column(nullable = false)
    private boolean active = true;

    public Doctor() {}

    public Doctor(UserEntity user, Department department, String specialization, String roomNumber, double consultationFee, int maxDailyTokens) {
        this.user = user;
        this.department = department;
        this.specialization = specialization;
        this.roomNumber = roomNumber;
        this.consultationFee = consultationFee;
        this.maxDailyTokens = maxDailyTokens;
    }

    public Long getId() {
        return id;
    }

    public UserEntity getUser() {
        return user;
    }

    public void setUser(UserEntity user) {
        this.user = user;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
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
