package com.healthcare.etoken.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class BookTokenRequest {

    @NotNull(message = "Doctor ID is required")
    private Long doctorId;

    private LocalDate appointmentDate;

    private String notes;

    public BookTokenRequest() {}

    public BookTokenRequest(Long doctorId, LocalDate appointmentDate, String notes) {
        this.doctorId = doctorId;
        this.appointmentDate = appointmentDate;
        this.notes = notes;
    }

    public Long getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(Long doctorId) {
        this.doctorId = doctorId;
    }

    public LocalDate getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(LocalDate appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
