package com.healthcare.etoken.security;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/public/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final CustomUserDetailsService userDetailsService;

    public AuthController(UserRepository userRepository,
                           PasswordEncoder passwordEncoder,
                           CustomUserDetailsService userDetailsService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.userDetailsService = userDetailsService;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public void register(@Valid @RequestBody RegisterRequest request) {
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Email already in use");
        }

        UserEntity entity = new UserEntity(
                request.getEmail().toLowerCase(),
                request.getFullName(),
                passwordEncoder.encode(request.getPassword()),
                request.getRole() == null ? AppUserRole.PATIENT : request.getRole()
        );
        userRepository.save(entity);
    }

    /**
     * NOTE: This endpoint is kept only for programmatic logins.
     * The browser UI uses Spring Security form login at POST /login.
     */
    @PostMapping("/login")
    @ResponseStatus(HttpStatus.OK)
    public void login(@Valid @RequestBody AuthRequest request, HttpServletRequest httpServletRequest) {
        // Manual auth to establish SecurityContext + session persistence.
        UserDetails details = userDetailsService.loadUserByUsername(request.getEmail().toLowerCase());
        if (!passwordEncoder.matches(request.getPassword(), details.getPassword())) {
            throw new IllegalArgumentException("Invalid credentials");
        }

        Authentication auth = new UsernamePasswordAuthenticationToken(details, null, details.getAuthorities());
        SecurityContextHolder.getContext().setAuthentication(auth);

        // Force creation of session so subsequent requests see the authentication.
        httpServletRequest.getSession(true);
    }

    @PostMapping("/logout")
    @ResponseStatus(HttpStatus.OK)
    public void logout() {
        SecurityContextHolder.clearContext();
    }
}



