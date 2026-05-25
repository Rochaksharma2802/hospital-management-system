package com.HospitalProj.HospitalManagement.Service;

import com.HospitalProj.HospitalManagement.Entity.Doctor;
import com.HospitalProj.HospitalManagement.Entity.Patient;
import com.HospitalProj.HospitalManagement.dto.CreatePatientRequest;
import com.HospitalProj.HospitalManagement.dto.UpdatePatientRequest;
import com.HospitalProj.HospitalManagement.repository.DoctorRepository;
import com.HospitalProj.HospitalManagement.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;

    private final DoctorRepository doctorRepository;
    @Transactional
    public Patient getPatientById(Long id)
    {
        Patient p1 = patientRepository.findById(id).orElseThrow();
        //Transactional annotation puts p1 line in the persistenceContext
        //and hence when p2 is not excuted coz it is already there in the persistence
        //Context

//        patient.save(p1); This is not required because of Transactional Keyword
        //Dirty checking is done at last and changes are saved

        return p1;
    }

    @Transactional
    public List<Patient> findAllPatientsList()
    {
        List<Patient> AP = patientRepository.findAll();
        return AP;
    }

    @Transactional
    public List<Doctor> getDocs()
    {
        List<Doctor> alldocs = doctorRepository.findAll();
        return alldocs;
    }


    public Patient createPatient(CreatePatientRequest req) {
        Patient p = new Patient();
        p.setName(req.getName());
        p.setDateOfBirth(req.getDateOfBirth());
        p.setEmail(req.getEmail());
        p.setGender(req.getGender());
        p.setBloodgrp(req.getBloodgrp());
        // createdAt @CreationTimestamp se auto set ho jaayega
        return patientRepository.save(p);
    }


    @Transactional
    public Patient updatePatient(Long id, UpdatePatientRequest req) {
        Patient p = patientRepository.findById(id).orElseThrow(); // throws if not found

        if (req.getName() != null)        p.setName(req.getName());
        if (req.getDateOfBirth() != null) p.setDateOfBirth(req.getDateOfBirth());
        if (req.getEmail() != null)       p.setEmail(req.getEmail());
        if (req.getGender() != null)      p.setGender(req.getGender());
        if (req.getBloodgrp() != null)    p.setBloodgrp(req.getBloodgrp());

        return patientRepository.save(p);
    }


    @Transactional
    public void deletePatient(Long id) {
        Patient p = patientRepository.findById(id).orElseThrow(); // throws if not found
        patientRepository.delete(p);
    }



}

