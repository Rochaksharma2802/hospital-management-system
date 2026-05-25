package com.HospitalProj.HospitalManagement.Controller;

import com.HospitalProj.HospitalManagement.Entity.Appointment;
import com.HospitalProj.HospitalManagement.Service.AppointmentService;
import com.HospitalProj.HospitalManagement.dto.UpdateAppointmentRequest;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/appointment")
public class AppointmentController {

    private final AppointmentService appointmentService;
    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @GetMapping
    public List<Appointment> all() {
        return appointmentService.getAll();
    }


    @GetMapping("/{id}") public Appointment one(@PathVariable Long id) { return appointmentService.getById(id); }

    @PostMapping
    public Appointment create(@RequestBody Appointment appointment,
                              @RequestParam Long doctorId,
                              @RequestParam Long patientId) {
        return appointmentService.createAppointment(appointment, doctorId, patientId);
    }

    @PutMapping("/{id}")
    public Appointment update(@PathVariable Long id,
                              @RequestBody UpdateAppointmentRequest req) {
        return appointmentService.updateAppointment(id, req);
    }

    @PutMapping("/{id}/reassign/{doctorId}")
    public Appointment reassign(@PathVariable Long id, @PathVariable Long doctorId) {
        return appointmentService.reAssignAppointmentToAnotherDoctor(id, doctorId);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { appointmentService.deleteAppointment(id); }
}
