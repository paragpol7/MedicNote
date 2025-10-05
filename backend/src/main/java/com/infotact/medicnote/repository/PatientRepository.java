package com.infotact.medicnote.repository;

import com.infotact.medicnote.model.Patient;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PatientRepository extends MongoRepository<Patient, String> {}
