package com.healthcare.etoken.security;

import com.healthcare.etoken.model.*;
import com.healthcare.etoken.repository.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Component
public class DefaultAdminSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final DepartmentRepository departmentRepository;
    private final DoctorRepository doctorRepository;
    private final ETokenRepository eTokenRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${security.default-admin-username:admin@hospital.com}")
    private String defaultAdminUsername;

    @Value("${security.default-admin-password:admin12345}")
    private String defaultAdminPassword;

    public DefaultAdminSeeder(UserRepository userRepository,
                              DepartmentRepository departmentRepository,
                              DoctorRepository doctorRepository,
                              ETokenRepository eTokenRepository,
                              PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.departmentRepository = departmentRepository;
        this.doctorRepository = doctorRepository;
        this.eTokenRepository = eTokenRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        // 1. Seed Admin
        String adminEmail = defaultAdminUsername.trim().toLowerCase();
        UserEntity admin = userRepository.findByEmail(adminEmail).orElseGet(() ->
                userRepository.save(new UserEntity(adminEmail, "System Administrator", passwordEncoder.encode(defaultAdminPassword), AppUserRole.ADMIN))
        );

        // Also seed "admin" alias if different
        if (!adminEmail.equalsIgnoreCase("admin")) {
            userRepository.findByEmail("admin").orElseGet(() ->
                    userRepository.save(new UserEntity("admin", "Default Admin", passwordEncoder.encode("admin12345"), AppUserRole.ADMIN))
            );
        }

        // 2. Seed Departments
        Department cardio = seedDepartment("Cardiology", "CARD", "Heart & Vascular Care OPD", "fa-heartbeat");
        Department derm = seedDepartment("Dermatology", "DERM", "Skin, Hair & Cosmetic Care", "fa-user-md");
        Department peds = seedDepartment("Pediatrics", "PED", "Child & Newborn Healthcare", "fa-child");
        Department ortho = seedDepartment("Orthopedics", "ORTH", "Bone, Joint & Muscle Care", "fa-bone");

        // 3. Seed Doctors
        Doctor docCardio = seedDoctor("dr.smith@hospital.com", "Dr. A. Smith", "Cardiology Specialist", "Room 101", cardio, 60.0, 30);
        Doctor docDerm = seedDoctor("dr.johnson@hospital.com", "Dr. B. Johnson", "Dermatologist & Cosmetologist", "Room 204", derm, 50.0, 25);
        Doctor docPeds = seedDoctor("dr.lee@hospital.com", "Dr. C. Lee", "Pediatric Surgeon", "Room 305", peds, 45.0, 35);

        // 4. Seed Patients
        UserEntity patient1 = seedUser("patient@hospital.com", "John Doe", "patient12345", AppUserRole.PATIENT);
        UserEntity patient2 = seedUser("sarah@example.com", "Sarah Williams", "patient12345", AppUserRole.PATIENT);
        UserEntity patient3 = seedUser("michael@example.com", "Michael Brown", "patient12345", AppUserRole.PATIENT);

        // 5. Seed Sample E-Tokens for Today
        LocalDate today = LocalDate.now();
        if (eTokenRepository.countByAppointmentDate(today) == 0) {
            // Token 1 - Called
            EToken t1 = new EToken("CARD-101", 101, patient1, docCardio, cardio, today, LocalTime.of(9, 0));
            t1.setStatus(ETokenStatus.CALLED);
            eTokenRepository.save(t1);

            // Token 2 - Booked
            EToken t2 = new EToken("CARD-102", 102, patient2, docCardio, cardio, today, LocalTime.of(9, 15));
            t2.setStatus(ETokenStatus.BOOKED);
            eTokenRepository.save(t2);

            // Token 3 - Booked
            EToken t3 = new EToken("CARD-103", 103, patient3, docCardio, cardio, today, LocalTime.of(9, 30));
            t3.setStatus(ETokenStatus.BOOKED);
            eTokenRepository.save(t3);

            // Derm Token 1 - Called
            EToken t4 = new EToken("DERM-101", 101, patient2, docDerm, derm, today, LocalTime.of(9, 0));
            t4.setStatus(ETokenStatus.CALLED);
            eTokenRepository.save(t4);
        }
    }

    private Department seedDepartment(String name, String code, String description, String icon) {
        return departmentRepository.findByCode(code).orElseGet(() ->
                departmentRepository.save(new Department(name, code, description, icon))
        );
    }

    private UserEntity seedUser(String email, String name, String password, AppUserRole role) {
        return userRepository.findByEmail(email.toLowerCase()).orElseGet(() ->
                userRepository.save(new UserEntity(email.toLowerCase(), name, passwordEncoder.encode(password), role))
        );
    }

    private Doctor seedDoctor(String email, String name, String spec, String room, Department dept, double fee, int maxTokens) {
        UserEntity user = seedUser(email, name, "doctor12345", AppUserRole.DOCTOR);
        return doctorRepository.findByUser(user).orElseGet(() ->
                doctorRepository.save(new Doctor(user, dept, spec, room, fee, maxTokens))
        );
    }
}
