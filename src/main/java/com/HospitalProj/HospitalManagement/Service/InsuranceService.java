package com.HospitalProj.HospitalManagement.Service;

import com.HospitalProj.HospitalManagement.Entity.Insurance;
import com.HospitalProj.HospitalManagement.Entity.Patient;
import com.HospitalProj.HospitalManagement.repository.InsuranceRepository;
import com.HospitalProj.HospitalManagement.repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
//@AllArgsConstructor
@RequiredArgsConstructor// this will automatically create
// a constructor Injection DI, required a final Keyword
public class InsuranceService {

    @Autowired
    private  InsuranceRepository insuranceRepository;
    @Autowired
    private  PatientRepository patientRepository;

    @Transactional
    public Patient assignInsuranceToPatient(Insurance insurance, Long patientId)
    {
        Patient patient = patientRepository.findById(patientId).orElseThrow(
                ()->(new EntityNotFoundException("Patient not found with id "+ patientId))
        );

        patient.setInsurance(insurance);

        insurance.setPatient(patient);//This is to just maintain the bdirectional
        //consistency and if you want to use the updated patient details anywhere else
        //the code

//        patientRepository.save(patient);

        return patient;
    }

    @Transactional
    public Patient disassociateInsuranceFromPatient(Long patient_id)
    {
        Patient patient = patientRepository.findById(patient_id).orElseThrow(()->new EntityNotFoundException(
                "Patient does not exist" + patient_id
        ));

//        Appointment appointment = appointmentRepository.findById(appointment_Id).orElseThrow();

        patient.setInsurance(null);

        return patient;

    }
}
