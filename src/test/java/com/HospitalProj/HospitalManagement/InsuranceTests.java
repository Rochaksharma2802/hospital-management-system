//package com.HospitalProj.HospitalManagement;
//
//import com.HospitalProj.HospitalManagement.Entity.Appointment;
//import com.HospitalProj.HospitalManagement.Entity.Insurance;
//import com.HospitalProj.HospitalManagement.Entity.Patient;
//import com.HospitalProj.HospitalManagement.Service.AppointmentService;
//import com.HospitalProj.HospitalManagement.Service.InsuranceService;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//
//import java.time.LocalDate;
//import java.time.LocalDateTime;
//
//@SpringBootTest
//public class InsuranceTests {
//
//
//    @Autowired
//    private InsuranceService insuranceService;
//
//    @Autowired
//    private AppointmentService appointmentService;
//
//    @Test
//    public void testInsurance(){
//
//        Insurance insurance = Insurance.builder().
//                policyNumber("HDFC_1234").
//                provider("HDFC").
//                validUntil(LocalDate.of(2030,12,12)).
//                build();
//
////        Patient patient = insuranceService.assignInsuranceToPatient(insurance,1L);
//
//        var newPatient = insuranceService.disassociateInsuranceFromPatient(1L);
//
////        System.out.println(newPatient);
//
//    }
//
//    @Test
//    public void testCreateAppointment()
//    {
//        Appointment appointment = Appointment.builder()
//                .appointmentDate(LocalDateTime.of(2025,11,1,14,0,0))
//                .reason("Cancer")
//                .build();
//
//        var newAppointment = appointmentService.createAppointment(appointment,1L,1L);
//        //var was introduced in JAVA 10, and is a contextualKeyword
//        System.out.println(newAppointment);
//
//        //Since it is a ManyToOne side the fetch.TYPE is eager and hence no problem will
//        //occur in Test
//
//
//        //Reassigning newAppointment to 3L doc
//
//
//        var updateAppointment = appointmentService.reAssignAppointmentToAnotherDotor(newAppointment.getId(), 3L);
//
//        System.out.println(updateAppointment);
//    }
//
//
//
//
//
//}
