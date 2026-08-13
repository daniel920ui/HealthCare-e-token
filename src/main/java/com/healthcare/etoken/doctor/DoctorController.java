package com.healthcare.etoken.doctor;

import com.healthcare.etoken.dto.DoctorDTO;
import com.healthcare.etoken.dto.ETokenResponse;
import com.healthcare.etoken.security.AppUserRole;
import com.healthcare.etoken.security.CurrentUserService;
import com.healthcare.etoken.security.ProfileResponse;
import com.healthcare.etoken.security.UserEntity;
import com.healthcare.etoken.security.UserRepository;
import com.healthcare.etoken.service.DoctorService;
import com.healthcare.etoken.service.ETokenService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/doctor")
public class DoctorController {

    private final UserRepository userRepository;
    private final CurrentUserService currentUserService;
    private final DoctorService doctorService;
    private final ETokenService eTokenService;

    public DoctorController(UserRepository userRepository,
                            CurrentUserService currentUserService,
                            DoctorService doctorService,
                            ETokenService eTokenService) {
        this.userRepository = userRepository;
        this.currentUserService = currentUserService;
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

        if (user.getRole() != AppUserRole.DOCTOR) {
            throw new IllegalStateException("Current user is not a DOCTOR");
        }

        return new ProfileResponse(user.getEmail(), user.getFullName(), user.getRole());
    }

    @GetMapping("/profile")
    public DoctorDTO getProfile() {
        String email = currentUserService.getCurrentEmail();
        return doctorService.getDoctorByEmail(email);
    }

    @GetMapping("/queue/today")
    public List<ETokenResponse> getTodayQueue() {
        String email = currentUserService.getCurrentEmail();
        return eTokenService.getDoctorTodayQueue(email);
    }

    @GetMapping("/queue/current")
    public ETokenResponse getCurrentToken() {
        String email = currentUserService.getCurrentEmail();
        return eTokenService.getDoctorCurrentToken(email);
    }

    @PostMapping("/queue/call-next")
    public ETokenResponse callNext() {
        String email = currentUserService.getCurrentEmail();
        return eTokenService.callNextToken(email);
    }

    @PostMapping("/queue/{id}/complete")
    public ETokenResponse completeToken(@PathVariable Long id, @RequestBody(required = false) Map<String, String> body) {
        String email = currentUserService.getCurrentEmail();
        String notes = body != null ? body.get("notes") : null;
        return eTokenService.completeToken(email, id, notes);
    }

    @PostMapping("/queue/{id}/cancel")
    public ETokenResponse cancelToken(@PathVariable Long id) {
        String email = currentUserService.getCurrentEmail();
        return eTokenService.cancelToken(id, email);
    }
}
