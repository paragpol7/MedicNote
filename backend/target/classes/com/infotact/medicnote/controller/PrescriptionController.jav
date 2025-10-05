package com.infotact.medicnote.controller;

import com.infotact.medicnote.model.Prescription;
import com.infotact.medicnote.repository.PrescriptionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/prescriptions")
public class PrescriptionController {

    @Autowired
    private PrescriptionRepository prescriptionRepository;

    @PostMapping
    public ResponseEntity<?> createPrescription(@RequestBody Prescription prescription) {
        prescriptionRepository.save(prescription);
        return ResponseEntity.ok("Prescription created (placeholder)");
    }

    @GetMapping
    public ResponseEntity<List<Prescription>> getPrescriptions() {
        return ResponseEntity.ok(prescriptionRepository.findAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updatePrescription(@PathVariable String id, @RequestBody Prescription prescription) {
        prescription.setId(id);
        prescriptionRepository.save(prescription);
        return ResponseEntity.ok("Prescription updated (placeholder)");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletePrescription(@PathVariable String id) {
        prescriptionRepository.deleteById(id);
        return ResponseEntity.ok("Prescription deleted (placeholder)");
    }
}
