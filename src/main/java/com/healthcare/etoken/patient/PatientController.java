package com.healthcare.etoken.patient;

import com.healthcare.etoken.dto.BookTokenRequest;
import com.healthcare.etoken.dto.ETokenResponse;
import com.healthcare.etoken.model.EToken;
import com.healthcare.etoken.security.AppUserRole;
import com.healthcare.etoken.security.CurrentUserService;
import com.healthcare.etoken.security.ProfileResponse;
import com.healthcare.etoken.security.UserEntity;
import com.healthcare.etoken.security.UserRepository;
import com.healthcare.etoken.service.ETokenService;
import com.healthcare.etoken.service.PdfReportService;
import com.healthcare.etoken.service.QRCodeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patient")
public class PatientController {

    private final UserRepository userRepository;
    private final CurrentUserService currentUserService;
    private final ETokenService eTokenService;
    private final PdfReportService pdfReportService;
    private final QRCodeService qrCodeService;

    public PatientController(UserRepository userRepository,
                             CurrentUserService currentUserService,
                             ETokenService eTokenService,
                             PdfReportService pdfReportService,
                             QRCodeService qrCodeService) {
        this.userRepository = userRepository;
        this.currentUserService = currentUserService;
        this.eTokenService = eTokenService;
        this.pdfReportService = pdfReportService;
        this.qrCodeService = qrCodeService;
    }

    @GetMapping("/me")
    public ProfileResponse me() {
        String email = currentUserService.getCurrentEmail();
        if (email == null) {
            throw new IllegalStateException("No authenticated user");
        }

        UserEntity user = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalStateException("User not found for email: " + email));

        if (user.getRole() != AppUserRole.PATIENT) {
            throw new IllegalStateException("Current user is not a PATIENT");
        }

        return new ProfileResponse(user.getEmail(), user.getFullName(), user.getRole());
    }

    @PostMapping("/tokens/book")
    public ETokenResponse bookToken(@Valid @RequestBody BookTokenRequest request) {
        String email = currentUserService.getCurrentEmail();
        return eTokenService.bookToken(email, request);
    }

    @GetMapping("/tokens/my")
    public List<ETokenResponse> getMyTokens() {
        String email = currentUserService.getCurrentEmail();
        return eTokenService.getPatientTokens(email);
    }

    @PostMapping("/tokens/{id}/cancel")
    public ETokenResponse cancelToken(@PathVariable Long id) {
        String email = currentUserService.getCurrentEmail();
        return eTokenService.cancelToken(id, email);
    }

    @GetMapping("/tokens/{id}/pdf")
    public ResponseEntity<byte[]> downloadPdfPass(@PathVariable Long id) {
        EToken token = eTokenService.getETokenEntity(id);
        byte[] pdfBytes = pdfReportService.generateTokenPdf(token);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"Token-" + token.getTokenNumber() + ".pdf\"")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdfBytes);
    }

    @GetMapping(value = "/tokens/{id}/qr", produces = MediaType.IMAGE_PNG_VALUE)
    public ResponseEntity<byte[]> getQrCode(@PathVariable Long id) {
        EToken token = eTokenService.getETokenEntity(id);
        byte[] qrBytes = qrCodeService.generateQRCodeImage(token.getTokenUuid() != null ? token.getTokenUuid() : token.getTokenNumber(), 250, 250);

        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_PNG)
                .body(qrBytes);
    }
}
