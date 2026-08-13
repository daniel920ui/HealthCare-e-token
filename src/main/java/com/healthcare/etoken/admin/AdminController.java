package com.healthcare.etoken.admin;

import com.healthcare.etoken.dto.*;
import com.healthcare.etoken.security.AppUserRole;
import com.healthcare.etoken.security.CurrentUserService;
import com.healthcare.etoken.security.ProfileResponse;
import com.healthcare.etoken.security.UserEntity;
import com.healthcare.etoken.security.UserRepository;
import com.healthcare.etoken.service.DepartmentService;
import com.healthcare.etoken.service.DoctorService;
import com.healthcare.etoken.service.ETokenService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final UserRepository userRepository;
    private final CurrentUserService currentUserService;
    private final DepartmentService departmentService;
    private final DoctorService doctorService;
    private final ETokenService eTokenService;

    public AdminController(UserRepository userRepository,
                           CurrentUserService currentUserService,
                           DepartmentService departmentService,
                           DoctorService doctorService,
                           ETokenService eTokenService) {
        this.userRepository = userRepository;
        this.currentUserService = currentUserService;
        this.departmentService = departmentService;
        this.doctorService = doctorService;
        this.eTokenService = eTokenService;
    }

    @GetMapping("/me")
    public ProfileResponse me() {
        String email = currentUserService.getCurrentEmail();
        if (email == null) {
            throw new IllegalStateException("No authenticated user");
        }

        UserEntity user = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalStateException("User not found for email: " + email));

        if (user.getRole() != AppUserRole.ADMIN) {
            throw new IllegalStateException("Current user is not an ADMIN");
        }

        return new ProfileResponse(user.getEmail(), user.getFullName(), user.getRole());
    }

    @GetMapping("/stats")
    public AdminStatsResponse getStats() {
        return eTokenService.getAdminStats();
    }

    @GetMapping("/departments")
    public List<DepartmentDTO> getAllDepartments() {
        return departmentService.getAllDepartments();
    }

    @PostMapping("/departments")
    public DepartmentDTO createDepartment(@RequestBody DepartmentDTO dto) {
        return departmentService.createDepartment(dto);
    }

    @PutMapping("/departments/{id}")
    public DepartmentDTO updateDepartment(@PathVariable Long id, @RequestBody DepartmentDTO dto) {
        return departmentService.updateDepartment(id, dto);
    }

    @DeleteMapping("/departments/{id}")
    public void deleteDepartment(@PathVariable Long id) {
        departmentService.deleteDepartment(id);
    }

    @GetMapping("/doctors")
    public List<DoctorDTO> getAllDoctors() {
        return doctorService.getAllActiveDoctors();
    }

    @PostMapping("/doctors")
    public DoctorDTO createDoctor(@RequestBody DoctorDTO dto) {
        return doctorService.createDoctor(dto, "doctor12345");
    }

    @PutMapping("/doctors/{id}")
    public DoctorDTO updateDoctor(@PathVariable Long id, @RequestBody DoctorDTO dto) {
        return doctorService.updateDoctor(id, dto);
    }

    @GetMapping("/tokens")
    public List<ETokenResponse> getAllTokensToday() {
        return eTokenService.getAllTokensToday();
    }

    @GetMapping("/users")
    public List<ProfileResponse> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(u -> new ProfileResponse(u.getEmail(), u.getFullName(), u.getRole()))
                .toList();
    }
}
