package com.healthcare.etoken.security;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WebLoginViewController {

    @GetMapping("/login")
    public String loginPage() {
        return "forward:/login.html";
    }

    @GetMapping("/register")
    public String registerPage() {
        return "forward:/register.html";
    }

    @GetMapping("/patient-dashboard")
    public String patientDashboard() {
        return "forward:/patient-dashboard.html";
    }

    @GetMapping("/doctor-dashboard")
    public String doctorDashboard() {
        return "forward:/doctor-dashboard.html";
    }

    @GetMapping("/admin-dashboard")
    public String adminDashboard() {
        return "forward:/admin-dashboard.html";
    }

    @GetMapping("/live-queue")
    public String liveQueue() {
        return "forward:/live-queue.html";
    }
}
