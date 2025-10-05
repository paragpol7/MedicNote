package com.infotact.medicnote.controller;

import com.infotact.medicnote.model.Doctor;
import com.infotact.medicnote.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private DoctorRepository doctorRepository;

    // Register doctor
    @PostMapping("/register")
    public ResponseEntity<?> registerDoctor(@RequestBody Doctor doctor) {
        doctorRepository.save(doctor);
        return ResponseEntity.ok("Doctor registered successfully");
    }

    // Login doctor
    @PostMapping("/login")
    public ResponseEntity<?> loginDoctor(@RequestBody Doctor loginRequest) {
        Optional<Doctor> doctorOpt = doctorRepository.findByEmail(loginRequest.getEmail());
        if (doctorOpt.isPresent() && doctorOpt.get().getPassword().equals(loginRequest.getPassword())) {
            return ResponseEntity.ok("Login successful (JWT placeholder)");
        } else {
            return ResponseEntity.status(401).body("Invalid credentials");
        }
    }
}
