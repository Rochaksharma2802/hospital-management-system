package com.HospitalProj.HospitalManagement.Controller;

import com.HospitalProj.HospitalManagement.Entity.Patient;
import com.HospitalProj.HospitalManagement.Service.PatientService;
import com.HospitalProj.HospitalManagement.dto.CreatePatientRequest;
import com.HospitalProj.HospitalManagement.dto.UpdatePatientRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patient")
public class PatientController {

    @Autowired
    PatientService patientService;

    @GetMapping("/allPatients")
    public List<Patient> findPatient()
    {
        List<Patient> AP = patientService.findAllPatientsList();
        return AP;
    }

    @PutMapping("/updatePatient/{id}")
    public ResponseEntity<Patient> updatePatient(@PathVariable Long id,
                                                 @Valid @RequestBody UpdatePatientRequest req) {
        Patient updated = patientService.updatePatient(id, req);
        return ResponseEntity.ok(updated);
    }


    @PostMapping("/newPatient")
    public ResponseEntity<Patient> createPatient(@Valid @RequestBody CreatePatientRequest req) {
        Patient saved = patientService.createPatient(req);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }


    @DeleteMapping("/deletePatient/{id}")
    public ResponseEntity<Void> deletePatient(@PathVariable Long id) {
        patientService.deletePatient(id);
        return ResponseEntity.noContent().build();
    }






}
