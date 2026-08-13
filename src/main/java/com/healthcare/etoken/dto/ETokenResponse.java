package com.healthcare.etoken.dto;

import com.healthcare.etoken.model.EToken;
import com.healthcare.etoken.model.ETokenStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class ETokenResponse {

    private Long id;
    private String tokenNumber;
    private int sequenceNumber;
    private Long patientId;
    private String patientName;
    private String patientEmail;
    private Long doctorId;
    private String doctorName;
    private String roomNumber;
    private Long departmentId;
    private String departmentName;
    private LocalDate appointmentDate;
    private LocalTime estimatedTime;
    private ETokenStatus status;
    private String tokenUuid;
    private String notes;
    private LocalDateTime createdAt;
    private LocalDateTime calledAt;
    private LocalDateTime completedAt;

    private int patientsAhead;
    private int estimatedWaitMinutes;

    public ETokenResponse() {}

    public ETokenResponse(EToken token) {
        this.id = token.getId();
        this.tokenNumber = token.getTokenNumber();
        this.sequenceNumber = token.getSequenceNumber();
        if (token.getPatient() != null) {
            this.patientId = token.getPatient().getId();
            this.patientName = token.getPatient().getFullName();
            this.patientEmail = token.getPatient().getEmail();
        }
        if (token.getDoctor() != null) {
            this.doctorId = token.getDoctor().getId();
            if (token.getDoctor().getUser() != null) {
                this.doctorName = token.getDoctor().getUser().getFullName();
            }
            this.roomNumber = token.getDoctor().getRoomNumber();
        }
        if (token.getDepartment() != null) {
            this.departmentId = token.getDepartment().getId();
            this.departmentName = token.getDepartment().getName();
        }
        this.appointmentDate = token.getAppointmentDate();
        this.estimatedTime = token.getEstimatedTime();
        this.status = token.getStatus();
        this.tokenUuid = token.getTokenUuid();
        this.notes = token.getNotes();
        this.createdAt = token.getCreatedAt();
        this.calledAt = token.getCalledAt();
        this.completedAt = token.getCompletedAt();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTokenNumber() {
        return tokenNumber;
    }

    public void setTokenNumber(String tokenNumber) {
        this.tokenNumber = tokenNumber;
    }

    public int getSequenceNumber() {
        return sequenceNumber;
    }

    public void setSequenceNumber(int sequenceNumber) {
        this.sequenceNumber = sequenceNumber;
    }

    public Long getPatientId() {
        return patientId;
    }

    public void setPatientId(Long patientId) {
        this.patientId = patientId;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public String getPatientEmail() {
        return patientEmail;
    }

    public void setPatientEmail(String patientEmail) {
        this.patientEmail = patientEmail;
    }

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

    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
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

    public LocalDate getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(LocalDate appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public LocalTime getEstimatedTime() {
        return estimatedTime;
    }

    public void setEstimatedTime(LocalTime estimatedTime) {
        this.estimatedTime = estimatedTime;
    }

    public ETokenStatus getStatus() {
        return status;
    }

    public void setStatus(ETokenStatus status) {
        this.status = status;
    }

    public String getTokenUuid() {
        return tokenUuid;
    }

    public void setTokenUuid(String tokenUuid) {
        this.tokenUuid = tokenUuid;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getCalledAt() {
        return calledAt;
    }

    public void setCalledAt(LocalDateTime calledAt) {
        this.calledAt = calledAt;
    }

    public LocalDateTime getCompletedAt() {
        return completedAt;
    }

    public void setCompletedAt(LocalDateTime completedAt) {
        this.completedAt = completedAt;
    }

    public int getPatientsAhead() {
        return patientsAhead;
    }

    public void setPatientsAhead(int patientsAhead) {
        this.patientsAhead = patientsAhead;
    }

    public int getEstimatedWaitMinutes() {
        return estimatedWaitMinutes;
    }

    public void setEstimatedWaitMinutes(int estimatedWaitMinutes) {
        this.estimatedWaitMinutes = estimatedWaitMinutes;
    }
}
