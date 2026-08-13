package com.healthcare.etoken.service;

import com.healthcare.etoken.dto.*;
import com.healthcare.etoken.model.*;
import com.healthcare.etoken.repository.*;
import com.healthcare.etoken.security.UserEntity;
import com.healthcare.etoken.security.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.*;

@Service
public class ETokenService {

    private final ETokenRepository eTokenRepository;
    private final DoctorRepository doctorRepository;
    private final DepartmentRepository departmentRepository;
    private final UserRepository userRepository;

    public ETokenService(ETokenRepository eTokenRepository,
                         DoctorRepository doctorRepository,
                         DepartmentRepository departmentRepository,
                         UserRepository userRepository) {
        this.eTokenRepository = eTokenRepository;
        this.doctorRepository = doctorRepository;
        this.departmentRepository = departmentRepository;
        this.userRepository = userRepository;
    }

    public ETokenResponse bookToken(String patientEmail, BookTokenRequest request) {
        UserEntity patient = userRepository.findByEmail(patientEmail.toLowerCase())
                .orElseThrow(() -> new IllegalArgumentException("Patient not found with email: " + patientEmail));

        Doctor doctor = doctorRepository.findById(request.getDoctorId())
                .orElseThrow(() -> new IllegalArgumentException("Doctor not found with id: " + request.getDoctorId()));

        if (!doctor.isActive()) {
            throw new IllegalArgumentException("Selected doctor is currently not available");
        }

        LocalDate appointmentDate = request.getAppointmentDate() != null ? request.getAppointmentDate() : LocalDate.now();

        // Check max tokens limit for doctor for that date
        long existingCount = eTokenRepository.countByDoctorIdAndAppointmentDateAndStatusIn(
                doctor.getId(), appointmentDate, List.of(ETokenStatus.BOOKED, ETokenStatus.CALLED, ETokenStatus.COMPLETED));

        if (existingCount >= doctor.getMaxDailyTokens()) {
            throw new IllegalArgumentException("Doctor has reached maximum token limit (" + doctor.getMaxDailyTokens() + ") for " + appointmentDate);
        }

        // Get highest sequence number for doctor on date
        Optional<EToken> lastToken = eTokenRepository.findTopByDoctorIdAndAppointmentDateOrderBySequenceNumberDesc(
                doctor.getId(), appointmentDate);

        int nextSequence = lastToken.map(t -> t.getSequenceNumber() + 1).orElse(101); // start sequence at 101 for realistic hospital feel

        String deptCode = doctor.getDepartment() != null ? doctor.getDepartment().getCode() : "DOC";
        String tokenNumber = deptCode + "-" + nextSequence;

        // Calculate estimated time slot
        LocalTime startTime = LocalTime.of(9, 0); // Default OPD start time
        int totalMinutes = (nextSequence - 101) * doctor.getAvgConsultationMinutes();
        LocalTime estimatedTime = startTime.plusMinutes(totalMinutes);

        EToken token = new EToken(tokenNumber, nextSequence, patient, doctor, doctor.getDepartment(), appointmentDate, estimatedTime);
        token.setNotes(request.getNotes());

        EToken savedToken = eTokenRepository.save(token);
        return populateTokenResponse(savedToken);
    }

    public List<ETokenResponse> getPatientTokens(String patientEmail) {
        return eTokenRepository.findByPatientEmailOrderByAppointmentDateDescCreatedAtDesc(patientEmail.toLowerCase())
                .stream()
                .map(this::populateTokenResponse)
                .toList();
    }

    public EToken getETokenEntity(Long id) {
        return eTokenRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Token not found with id: " + id));
    }

    public ETokenResponse getDoctorCurrentToken(String doctorEmail) {
        Doctor doctor = doctorRepository.findByUserEmail(doctorEmail.toLowerCase())
                .orElseThrow(() -> new IllegalArgumentException("Doctor profile not found for email: " + doctorEmail));

        LocalDate today = LocalDate.now();
        // Check for token in CALLED status
        Optional<EToken> calledToken = eTokenRepository.findTopByDoctorIdAndAppointmentDateAndStatusOrderBySequenceNumberAsc(
                doctor.getId(), today, ETokenStatus.CALLED);

        if (calledToken.isPresent()) {
            return populateTokenResponse(calledToken.get());
        }

        // Else check next BOOKED token
        Optional<EToken> bookedToken = eTokenRepository.findTopByDoctorIdAndAppointmentDateAndStatusOrderBySequenceNumberAsc(
                doctor.getId(), today, ETokenStatus.BOOKED);

        return bookedToken.map(this::populateTokenResponse).orElse(null);
    }

    public List<ETokenResponse> getDoctorTodayQueue(String doctorEmail) {
        Doctor doctor = doctorRepository.findByUserEmail(doctorEmail.toLowerCase())
                .orElseThrow(() -> new IllegalArgumentException("Doctor profile not found for email: " + doctorEmail));

        return eTokenRepository.findByDoctorIdAndAppointmentDateOrderBySequenceNumberAsc(doctor.getId(), LocalDate.now())
                .stream()
                .map(this::populateTokenResponse)
                .toList();
    }

    public ETokenResponse callNextToken(String doctorEmail) {
        Doctor doctor = doctorRepository.findByUserEmail(doctorEmail.toLowerCase())
                .orElseThrow(() -> new IllegalArgumentException("Doctor profile not found for email: " + doctorEmail));

        LocalDate today = LocalDate.now();

        // Complete any existing CALLED token if doctor calls next without completing
        eTokenRepository.findTopByDoctorIdAndAppointmentDateAndStatusOrderBySequenceNumberAsc(doctor.getId(), today, ETokenStatus.CALLED)
                .ifPresent(token -> {
                    token.setStatus(ETokenStatus.COMPLETED);
                    token.setCompletedAt(LocalDateTime.now());
                    eTokenRepository.save(token);
                });

        // Find next BOOKED token
        EToken nextToken = eTokenRepository.findTopByDoctorIdAndAppointmentDateAndStatusOrderBySequenceNumberAsc(doctor.getId(), today, ETokenStatus.BOOKED)
                .orElseThrow(() -> new IllegalStateException("No pending tokens in queue for today"));

        nextToken.setStatus(ETokenStatus.CALLED);
        nextToken.setCalledAt(LocalDateTime.now());
        return populateTokenResponse(eTokenRepository.save(nextToken));
    }

    public ETokenResponse completeToken(String doctorEmail, Long tokenId, String notes) {
        Doctor doctor = doctorRepository.findByUserEmail(doctorEmail.toLowerCase())
                .orElseThrow(() -> new IllegalArgumentException("Doctor profile not found for email: " + doctorEmail));

        EToken token = eTokenRepository.findById(tokenId)
                .orElseThrow(() -> new IllegalArgumentException("Token not found with id: " + tokenId));

        if (!token.getDoctor().getId().equals(doctor.getId())) {
            throw new IllegalArgumentException("Token does not belong to this doctor");
        }

        token.setStatus(ETokenStatus.COMPLETED);
        token.setCompletedAt(LocalDateTime.now());
        if (notes != null && !notes.isBlank()) {
            token.setNotes(notes);
        }

        return populateTokenResponse(eTokenRepository.save(token));
    }

    public ETokenResponse cancelToken(Long tokenId, String userEmail) {
        EToken token = eTokenRepository.findById(tokenId)
                .orElseThrow(() -> new IllegalArgumentException("Token not found with id: " + tokenId));

        token.setStatus(ETokenStatus.CANCELLED);
        return populateTokenResponse(eTokenRepository.save(token));
    }

    public LiveQueueResponse getLiveQueue() {
        LocalDate today = LocalDate.now();
        List<Doctor> activeDoctors = doctorRepository.findByActiveTrue();

        List<DoctorQueueSummaryDTO> summaries = new ArrayList<>();
        int totalToday = (int) eTokenRepository.countByAppointmentDate(today);
        int totalCompleted = (int) eTokenRepository.countByAppointmentDateAndStatus(today, ETokenStatus.COMPLETED);

        for (Doctor doctor : activeDoctors) {
            DoctorQueueSummaryDTO summary = new DoctorQueueSummaryDTO();
            summary.setDoctorId(doctor.getId());
            summary.setDoctorName("Dr. " + (doctor.getUser() != null ? doctor.getUser().getFullName() : "Unknown"));
            summary.setDepartmentName(doctor.getDepartment() != null ? doctor.getDepartment().getName() : "-");
            summary.setRoomNumber(doctor.getRoomNumber());

            // Current token calling
            Optional<EToken> calledToken = eTokenRepository.findTopByDoctorIdAndAppointmentDateAndStatusOrderBySequenceNumberAsc(
                    doctor.getId(), today, ETokenStatus.CALLED);

            summary.setCurrentTokenNumber(calledToken.map(EToken::getTokenNumber).orElse("NONE"));

            // Count booked and completed
            List<EToken> doctorTokensToday = eTokenRepository.findByDoctorIdAndAppointmentDateOrderBySequenceNumberAsc(doctor.getId(), today);

            int bookedCount = (int) doctorTokensToday.stream().filter(t -> t.getStatus() == ETokenStatus.BOOKED || t.getStatus() == ETokenStatus.CALLED).count();
            int completedCount = (int) doctorTokensToday.stream().filter(t -> t.getStatus() == ETokenStatus.COMPLETED).count();

            summary.setTotalBookedToday(bookedCount);
            summary.setTotalCompletedToday(completedCount);

            // Upcoming 5 tokens
            List<String> upcoming = doctorTokensToday.stream()
                    .filter(t -> t.getStatus() == ETokenStatus.BOOKED)
                    .map(EToken::getTokenNumber)
                    .limit(5)
                    .toList();

            summary.setUpcomingTokens(upcoming);
            summaries.add(summary);
        }

        return new LiveQueueResponse(today, totalToday, totalCompleted, summaries);
    }

    public AdminStatsResponse getAdminStats() {
        LocalDate today = LocalDate.now();
        long totalDepts = departmentRepository.count();
        long totalDoctors = doctorRepository.count();
        long totalPatients = userRepository.countByRole(com.healthcare.etoken.security.AppUserRole.PATIENT);
        long totalTokensToday = eTokenRepository.countByAppointmentDate(today);
        long completedToday = eTokenRepository.countByAppointmentDateAndStatus(today, ETokenStatus.COMPLETED);
        long bookedToday = eTokenRepository.countByAppointmentDateAndStatus(today, ETokenStatus.BOOKED);

        return new AdminStatsResponse(totalDepts, totalDoctors, totalPatients, totalTokensToday, completedToday, bookedToday);
    }

    public List<ETokenResponse> getAllTokensToday() {
        return eTokenRepository.findByAppointmentDateOrderByDoctorIdAscSequenceNumberAsc(LocalDate.now())
                .stream()
                .map(this::populateTokenResponse)
                .toList();
    }

    private ETokenResponse populateTokenResponse(EToken token) {
        ETokenResponse response = new ETokenResponse(token);
        if (token.getStatus() == ETokenStatus.BOOKED) {
            long ahead = eTokenRepository.countByDoctorIdAndAppointmentDateAndSequenceNumberLessThanAndStatusIn(
                    token.getDoctor().getId(),
                    token.getAppointmentDate(),
                    token.getSequenceNumber(),
                    List.of(ETokenStatus.BOOKED, ETokenStatus.CALLED)
            );
            response.setPatientsAhead((int) ahead);
            response.setEstimatedWaitMinutes((int) (ahead * token.getDoctor().getAvgConsultationMinutes()));
        } else {
            response.setPatientsAhead(0);
            response.setEstimatedWaitMinutes(0);
        }
        return response;
    }
}
