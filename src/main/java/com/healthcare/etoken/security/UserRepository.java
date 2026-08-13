package com.healthcare.etoken.security;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
    Optional<UserEntity> findByEmail(String email);
    long countByRole(AppUserRole role);
    java.util.List<UserEntity> findByRole(AppUserRole role);
}

