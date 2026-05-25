package com.HospitalProj.HospitalManagement;

import com.HospitalProj.HospitalManagement.Entity.Patient;
import com.HospitalProj.HospitalManagement.Service.PatientService;
import com.HospitalProj.HospitalManagement.repository.PatientRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.util.List;

@SpringBootTest
public class PatientTests {

    @Autowired
    private PatientRepository Patient;

    @Autowired
    private PatientService patientService;

    @Test
    public void testPatientRepository()
    {
        List<Patient> patientList = Patient.findAll();
        System.out.println(patientList);
    }

    @Test
    public void testTransactionMethods()
    {
        /*
        Patient patient = patientService.getPatientById(1L);
        System.out.println(patient);

        Patient patient1 = Patient.findByName("Anita Verma");
        System.out.println(patient1);


        LocalDate dob = LocalDate.of(1993,3,15);
        Patient p2 = Patient.findByDateOfBirthOrEmail(dob,"sneha.jain@example.com");
        System.out.println(p2);
        List<Patient> p = Patient.findByDateOfBirthBetween(LocalDate.of(1993,3,15),LocalDate.of(2000,7,8));
        for(Patient p1: p)
        {
            System.out.println(p1);
        }

        List<Patient> p3 = Patient.findByNameContainingOrderByIdDesc("a");
        for(Patient p1: p3)
        {
            System.out.println(p1);
        }

        List<Patient> PB = Patient.findByBloodGrp("B+");

        for(Patient p1: PB)
        {
            System.out.println(p1);
        }

        List<Patient> PBA = Patient.findByBornAfterDate(LocalDate.of(1990,1,1));
        for(Patient p1: PBA)
        {
            System.out.println(p1);
        }

        List<Object[]> bloodGrpType = Patient.countEachBloodGrpType();

        for(Object[] obj: bloodGrpType)
        {
            System.out.println(obj[0]+" "+obj[1]);//Whenever you write something inside sysout, toString method is automatically called
        }

      */

        Page<Patient> PA = Patient.findAllPatient((Pageable) PageRequest.of(3,2, Sort.by("name")));
        for(Patient p1: PA)
        {
            System.out.println(p1);
        }

        /*
        List<BloodGroupCountResponseEntity> bloodGrpType = Patient.countEachBloodGroupType();
        for(BloodGroupCountResponseEntity bloodGroupCountResponse : bloodGrpType)
        {
            System.out.println(bloodGroupCountResponse);
        }
        */



//        int Updates = Patient.updateNameWithId("Anitaaa",2L);
//        System.out.println(Updates);
    }



}
