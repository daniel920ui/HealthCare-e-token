package com.healthcare.etoken.repository;

import com.healthcare.etoken.model.Doctor;
import com.healthcare.etoken.security.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Long> {
    Optional<Doctor> findByUser(UserEntity user);
    Optional<Doctor> findByUserEmail(String email);
    List<Doctor> findByDepartmentIdAndActiveTrue(Long departmentId);
    List<Doctor> findByActiveTrue();
}
