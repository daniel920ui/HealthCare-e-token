package com.healthcare.etoken.service;

import com.healthcare.etoken.dto.DoctorDTO;
import com.healthcare.etoken.model.Department;
import com.healthcare.etoken.model.Doctor;
import com.healthcare.etoken.repository.DepartmentRepository;
import com.healthcare.etoken.repository.DoctorRepository;
import com.healthcare.etoken.security.AppUserRole;
import com.healthcare.etoken.security.UserEntity;
import com.healthcare.etoken.security.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorService {

    private final DoctorRepository doctorRepository;
    private final DepartmentRepository departmentRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DoctorService(DoctorRepository doctorRepository,
                         DepartmentRepository departmentRepository,
                         UserRepository userRepository,
                         PasswordEncoder passwordEncoder) {
        this.doctorRepository = doctorRepository;
        this.departmentRepository = departmentRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<DoctorDTO> getAllActiveDoctors() {
        return doctorRepository.findByActiveTrue()
                .stream()
                .map(DoctorDTO::new)
                .toList();
    }

    public List<DoctorDTO> getDoctorsByDepartment(Long departmentId) {
        return doctorRepository.findByDepartmentIdAndActiveTrue(departmentId)
                .stream()
                .map(DoctorDTO::new)
                .toList();
    }

    public DoctorDTO getDoctorByEmail(String email) {
        Doctor doctor = doctorRepository.findByUserEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("Doctor profile not found for email: " + email));
        return new DoctorDTO(doctor);
    }

    public DoctorDTO getDoctorById(Long id) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Doctor not found with id: " + id));
        return new DoctorDTO(doctor);
    }

    public DoctorDTO createDoctor(DoctorDTO dto, String defaultPassword) {
        Department dept = departmentRepository.findById(dto.getDepartmentId())
                .orElseThrow(() -> new IllegalArgumentException("Department not found with id: " + dto.getDepartmentId()));

        UserEntity user = userRepository.findByEmail(dto.getEmail().toLowerCase())
                .orElseGet(() -> {
                    UserEntity newUser = new UserEntity(
                            dto.getEmail().toLowerCase(),
                            dto.getDoctorName(),
                            passwordEncoder.encode(defaultPassword != null ? defaultPassword : "doctor12345"),
                            AppUserRole.DOCTOR
                    );
                    return userRepository.save(newUser);
                });

        Doctor doctor = new Doctor(user, dept, dto.getSpecialization(), dto.getRoomNumber(), dto.getConsultationFee(), dto.getMaxDailyTokens());
        if (dto.getAvailableSchedule() != null) {
            doctor.setAvailableSchedule(dto.getAvailableSchedule());
        }
        doctor.setActive(dto.isActive());
        return new DoctorDTO(doctorRepository.save(doctor));
    }

    public DoctorDTO updateDoctor(Long id, DoctorDTO dto) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Doctor not found with id: " + id));

        if (dto.getDepartmentId() != null) {
            Department dept = departmentRepository.findById(dto.getDepartmentId())
                    .orElseThrow(() -> new IllegalArgumentException("Department not found with id: " + dto.getDepartmentId()));
            doctor.setDepartment(dept);
        }

        if (dto.getDoctorName() != null && doctor.getUser() != null) {
            doctor.getUser().setFullName(dto.getDoctorName());
            userRepository.save(doctor.getUser());
        }

        if (dto.getSpecialization() != null) doctor.setSpecialization(dto.getSpecialization());
        if (dto.getRoomNumber() != null) doctor.setRoomNumber(dto.getRoomNumber());
        if (dto.getConsultationFee() > 0) doctor.setConsultationFee(dto.getConsultationFee());
        if (dto.getMaxDailyTokens() > 0) doctor.setMaxDailyTokens(dto.getMaxDailyTokens());
        if (dto.getAvgConsultationMinutes() > 0) doctor.setAvgConsultationMinutes(dto.getAvgConsultationMinutes());
        if (dto.getAvailableSchedule() != null) doctor.setAvailableSchedule(dto.getAvailableSchedule());
        doctor.setActive(dto.isActive());

        return new DoctorDTO(doctorRepository.save(doctor));
    }
}
