package com.example.vaxtrack.config;

import com.example.vaxtrack.model.clinic.Clinic;
import com.example.vaxtrack.model.clinic.ClinicDto;
import com.example.vaxtrack.model.clinic.ClinicRepository;
import com.example.vaxtrack.model.doctor.Doctor;
import com.example.vaxtrack.model.doctor.DoctorDto;
import com.example.vaxtrack.model.doctor.DoctorRepository;
import com.example.vaxtrack.model.login.LoginRequest;
import com.example.vaxtrack.model.login.LoginResponse;
import com.example.vaxtrack.model.parent.ParentDto;
import com.example.vaxtrack.model.parent.ParentRepository;
import com.example.vaxtrack.model.parent.ParentService;
import com.example.vaxtrack.model.registration.ClinicRegistrationResponse;
import com.example.vaxtrack.model.registration.RegistrationResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.Map;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final ParentService parentService;
    private final ClinicRepository clinicRepository;
    private final DoctorRepository doctorRepository;
    private final ParentRepository parentRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    // -------------------------------
    // 1️⃣ Parent registration
    // -------------------------------
    @PostMapping("/register/parent")
    public Mono<RegistrationResponse> registerParent(@Valid @RequestBody ParentDto dto) {
        return parentService.addParent(dto)
                .map(parent -> new RegistrationResponse(
                        "Parent registration successful. Kindly proceed to login",
                        parent.getId(),
                        parent.getFirstName(),
                        parent.getLastName(),
                        parent.getEmail(),
                        parent.getPhoneNumber(),
                        parent.getUsername()
                ));
    }

    // -------------------------------
    // 2️⃣ Clinic registration
    // -------------------------------
    @PostMapping("/register/clinic")
    public Mono<ClinicRegistrationResponse> registerClinic(@Valid @RequestBody ClinicDto dto) {
        Clinic clinic = new Clinic();
        clinic.setName(dto.getName());
        clinic.setAddress(dto.getAddress());
        clinic.setLocation(dto.getLocation());
        clinic.setPhoneNumber(dto.getPhoneNumber());
        clinic.setUsername(dto.getUsername());
        clinic.setPassword(passwordEncoder.encode(dto.getPassword()));

        return clinicRepository.save(clinic)
                .map(savedClinic -> new ClinicRegistrationResponse(
                        "Clinic registration successful. Kindly proceed to login",
                        savedClinic.getId(),
                        savedClinic.getName(),
                        savedClinic.getAddress(),
                        savedClinic.getLocation(),
                        savedClinic.getPhoneNumber(),
                        savedClinic.getUsername()
                ));
    }

    // -------------------------------
    // 3️⃣ Doctor registration
    // -------------------------------
    @PostMapping("/register/doctor")
    public Mono<RegistrationResponse> registerDoctor(@Valid @RequestBody DoctorDto dto) {
        Doctor doctor = new Doctor();
        doctor.setFirstName(dto.getFirstName());
        doctor.setLastName(dto.getLastName());
        doctor.setEmail(dto.getEmail());
        doctor.setPhoneNumber(dto.getPhoneNumber());
        doctor.setUsername(dto.getUsername());
        doctor.setPassword(passwordEncoder.encode(dto.getPassword()));

        return doctorRepository.save(doctor)
                .map(savedDoctor -> new RegistrationResponse(
                        "Doctor registration successful. Kindly proceed to login",
                        savedDoctor.getId(),
                        savedDoctor.getFirstName(),
                        savedDoctor.getLastName(),
                        savedDoctor.getEmail(),
                        savedDoctor.getPhoneNumber(),
                        savedDoctor.getUsername()
                ));
    }

    // -------------------------------
    // 4️⃣ Login (Parent, Doctor, Clinic)
    // -------------------------------
    @PostMapping("/login")
    public Mono<ResponseEntity<LoginResponse>> login(@RequestBody LoginRequest request) {
        return parentRepository.findByUsername(request.getUsername())
                .flatMap(parent -> checkPasswordAndGenerateToken(
                        parent.getUsername(), parent.getPassword(), request.getPassword(), "PARENT"))
                .switchIfEmpty(doctorRepository.findByUsername(request.getUsername())
                        .flatMap(doc -> checkPasswordAndGenerateToken(
                                doc.getUsername(), doc.getPassword(), request.getPassword(), "DOCTOR")))
                .switchIfEmpty(clinicRepository.findByUsername(request.getUsername())
                        .flatMap(clinic -> checkPasswordAndGenerateToken(
                                clinic.getUsername(), clinic.getPassword(), request.getPassword(), "CLINIC")))
                .map(ResponseEntity::ok)
                .switchIfEmpty(Mono.just(ResponseEntity
                        .status(HttpStatus.UNAUTHORIZED)
                        .body(new LoginResponse("Invalid username or password", null))));
    }

    private Mono<LoginResponse> checkPasswordAndGenerateToken(
            String username, String storedPassword, String rawPassword, String role) {

        if (passwordEncoder.matches(rawPassword, storedPassword)) {
            String accessToken = jwtService.generateAccessToken(username, role);
            String refreshToken = jwtService.generateRefreshToken(username);
            return Mono.just(new LoginResponse(accessToken, refreshToken, role, "Login successful"));
        }
        return Mono.empty();
    }

    // -------------------------------
    // 5️⃣ Refresh Token
    // -------------------------------
    @PostMapping("/refresh")
    public Mono<ResponseEntity<LoginResponse>> refresh(@RequestBody Map<String, String> request) {
        String refreshToken = request.get("refreshToken");

        try {
            String username = jwtService.extractUsername(refreshToken);
            if (jwtService.isTokenValid(refreshToken, username)) {
                String newAccessToken = jwtService.generateAccessToken(username, jwtService.extractRole(refreshToken));
                return Mono.just(ResponseEntity.ok(
                        new LoginResponse(newAccessToken, refreshToken, jwtService.extractRole(refreshToken), "Token refreshed")
                ));
            } else {
                return Mono.just(ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(new LoginResponse("Refresh token expired. Please login again.", null)));
            }
        } catch (Exception e) {
            return Mono.just(ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new LoginResponse("Invalid refresh token", null)));
        }
    }
}
