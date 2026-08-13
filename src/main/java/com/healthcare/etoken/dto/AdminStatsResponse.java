package com.healthcare.etoken.dto;

public class AdminStatsResponse {
    private long totalDepartments;
    private long totalDoctors;
    private long totalPatients;
    private long totalTokensToday;
    private long completedTokensToday;
    private long bookedTokensToday;

    public AdminStatsResponse() {}

    public AdminStatsResponse(long totalDepartments, long totalDoctors, long totalPatients, long totalTokensToday, long completedTokensToday, long bookedTokensToday) {
        this.totalDepartments = totalDepartments;
        this.totalDoctors = totalDoctors;
        this.totalPatients = totalPatients;
        this.totalTokensToday = totalTokensToday;
        this.completedTokensToday = completedTokensToday;
        this.bookedTokensToday = bookedTokensToday;
    }

    public long getTotalDepartments() {
        return totalDepartments;
    }

    public void setTotalDepartments(long totalDepartments) {
        this.totalDepartments = totalDepartments;
    }

    public long getTotalDoctors() {
        return totalDoctors;
    }

    public void setTotalDoctors(long totalDoctors) {
        this.totalDoctors = totalDoctors;
    }

    public long getTotalPatients() {
        return totalPatients;
    }

    public void setTotalPatients(long totalPatients) {
        this.totalPatients = totalPatients;
    }

    public long getTotalTokensToday() {
        return totalTokensToday;
    }

    public void setTotalTokensToday(long totalTokensToday) {
        this.totalTokensToday = totalTokensToday;
    }

    public long getCompletedTokensToday() {
        return completedTokensToday;
    }

    public void setCompletedTokensToday(long completedTokensToday) {
        this.completedTokensToday = completedTokensToday;
    }

    public long getBookedTokensToday() {
        return bookedTokensToday;
    }

    public void setBookedTokensToday(long bookedTokensToday) {
        this.bookedTokensToday = bookedTokensToday;
    }
}
