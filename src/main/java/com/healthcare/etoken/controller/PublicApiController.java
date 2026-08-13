package com.healthcare.etoken.controller;

import com.healthcare.etoken.dto.*;
import com.healthcare.etoken.service.DepartmentService;
import com.healthcare.etoken.service.DoctorService;
import com.healthcare.etoken.service.ETokenService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/public")
public class PublicApiController {

    private final DepartmentService departmentService;
    private final DoctorService doctorService;
    private final ETokenService eTokenService;

    public PublicApiController(DepartmentService departmentService,
                               DoctorService doctorService,
                               ETokenService eTokenService) {
        this.departmentService = departmentService;
        this.doctorService = doctorService;
        this.eTokenService = eTokenService;
    }

    @GetMapping("/departments")
    public List<DepartmentDTO> getActiveDepartments() {
        return departmentService.getAllActiveDepartments();
    }

    @GetMapping("/doctors")
    public List<DoctorDTO> getDoctors(@RequestParam(required = false) Long departmentId) {
        if (departmentId != null) {
            return doctorService.getDoctorsByDepartment(departmentId);
        }
        return doctorService.getAllActiveDoctors();
    }

    @GetMapping("/queue/live")
    public LiveQueueResponse getLiveQueue() {
        return eTokenService.getLiveQueue();
    }
}
