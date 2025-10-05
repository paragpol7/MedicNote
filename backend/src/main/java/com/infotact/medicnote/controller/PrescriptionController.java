package com.infotact.medicnote.controller;

import com.infotact.medicnote.model.Prescription;
import com.infotact.medicnote.repository.PrescriptionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/prescriptions")
public class PrescriptionController {

    @Autowired
    private PrescriptionRepository presRepo;

    @GetMapping
    public List<Prescription> getAll(){ return presRepo.findAll(); }

    @PostMapping
    public Prescription create(@RequestBody Prescription p){ return presRepo.save(p); }

    @GetMapping("/doctor/{doctorId}")
    public List<Prescription> byDoctor(@PathVariable String doctorId){
        return presRepo.findByDoctorId(doctorId);
    }

    @GetMapping("/patient/{patientId}")
    public List<Prescription> byPatient(@PathVariable String patientId){
        return presRepo.findByPatientId(patientId);
    }
}
