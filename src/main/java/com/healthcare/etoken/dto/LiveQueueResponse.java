package com.healthcare.etoken.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class LiveQueueResponse {
    private LocalDate date;
    private LocalDateTime lastUpdated;
    private int totalTokensToday;
    private int totalCompletedToday;
    private List<DoctorQueueSummaryDTO> doctorQueues;

    public LiveQueueResponse() {}

    public LiveQueueResponse(LocalDate date, int totalTokensToday, int totalCompletedToday, List<DoctorQueueSummaryDTO> doctorQueues) {
        this.date = date;
        this.lastUpdated = LocalDateTime.now();
        this.totalTokensToday = totalTokensToday;
        this.totalCompletedToday = totalCompletedToday;
        this.doctorQueues = doctorQueues;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public LocalDateTime getLastUpdated() {
        return lastUpdated;
    }

    public void setLastUpdated(LocalDateTime lastUpdated) {
        this.lastUpdated = lastUpdated;
    }

    public int getTotalTokensToday() {
        return totalTokensToday;
    }

    public void setTotalTokensToday(int totalTokensToday) {
        this.totalTokensToday = totalTokensToday;
    }

    public int getTotalCompletedToday() {
        return totalCompletedToday;
    }

    public void setTotalCompletedToday(int totalCompletedToday) {
        this.totalCompletedToday = totalCompletedToday;
    }

    public List<DoctorQueueSummaryDTO> getDoctorQueues() {
        return doctorQueues;
    }

    public void setDoctorQueues(List<DoctorQueueSummaryDTO> doctorQueues) {
        this.doctorQueues = doctorQueues;
    }
}
