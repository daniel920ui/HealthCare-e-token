package com.healthcare.etoken.repository;

import com.healthcare.etoken.model.EToken;
import com.healthcare.etoken.model.ETokenStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface ETokenRepository extends JpaRepository<EToken, Long> {

    List<EToken> findByPatientEmailOrderByAppointmentDateDescCreatedAtDesc(String email);

    List<EToken> findByDoctorIdAndAppointmentDateOrderBySequenceNumberAsc(Long doctorId, LocalDate appointmentDate);

    List<EToken> findByDoctorIdAndAppointmentDateAndStatusInOrderBySequenceNumberAsc(
            Long doctorId, LocalDate appointmentDate, List<ETokenStatus> statuses);

    Optional<EToken> findTopByDoctorIdAndAppointmentDateAndStatusOrderBySequenceNumberAsc(
            Long doctorId, LocalDate appointmentDate, ETokenStatus status);

    Optional<EToken> findTopByDoctorIdAndAppointmentDateOrderBySequenceNumberDesc(
            Long doctorId, LocalDate appointmentDate);

    long countByDoctorIdAndAppointmentDateAndStatusIn(
            Long doctorId, LocalDate appointmentDate, List<ETokenStatus> statuses);

    long countByDoctorIdAndAppointmentDateAndSequenceNumberLessThanAndStatusIn(
            Long doctorId, LocalDate appointmentDate, int sequenceNumber, List<ETokenStatus> statuses);

    List<EToken> findByAppointmentDateOrderByDoctorIdAscSequenceNumberAsc(LocalDate appointmentDate);

    long countByAppointmentDate(LocalDate appointmentDate);

    long countByAppointmentDateAndStatus(LocalDate appointmentDate, ETokenStatus status);

    Optional<EToken> findByTokenUuid(String tokenUuid);
}
