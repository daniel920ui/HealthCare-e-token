package com.healthcare.etoken.security;

public class ProfileResponse {
    private String email;
    private String fullName;
    private AppUserRole role;

    public ProfileResponse() {}

    public ProfileResponse(String email, String fullName, AppUserRole role) {
        this.email = email;
        this.fullName = fullName;
        this.role = role;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public AppUserRole getRole() {
        return role;
    }

    public void setRole(AppUserRole role) {
        this.role = role;
    }
}

