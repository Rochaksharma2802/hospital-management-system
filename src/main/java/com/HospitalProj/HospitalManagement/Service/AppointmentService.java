package com.HospitalProj.HospitalManagement.Service;

import com.HospitalProj.HospitalManagement.Entity.Appointment;
import com.HospitalProj.HospitalManagement.Entity.Doctor;
import com.HospitalProj.HospitalManagement.Entity.Patient;
import com.HospitalProj.HospitalManagement.dto.UpdateAppointmentRequest; // <-- adjust if your dto package differs
import com.HospitalProj.HospitalManagement.repository.AppointmentRepository;
import com.HospitalProj.HospitalManagement.repository.DoctorRepository;
import com.HospitalProj.HospitalManagement.repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;

    public AppointmentService(AppointmentRepository appointmentRepository,
                              PatientRepository patientRepository,
                              DoctorRepository doctorRepository) {
        this.appointmentRepository = appointmentRepository;
        this.patientRepository = patientRepository;
        this.doctorRepository = doctorRepository;
    }

    // ---------- READ ----------
    @Transactional
    public List<Appointment> getAll() {
        return appointmentRepository.findAll();
    }

    @Transactional
    public Appointment getById(Long id) {
        return appointmentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Appointment not found: " + id));
    }

    // ---------- CREATE ----------
    @Transactional
    public Appointment createAppointment(Appointment appointment, Long doctorId, Long patientId) {
        Doctor doctor = getDoctorOrThrow(doctorId);
        Patient patient = getPatientOrThrow(patientId);

        // Owning side MUST be set
        appointment.setDoctor(doctor);
        appointment.setPatient(patient);

        // Maintain bidirectional lists (null-safe)
        UpdatePatientAppointmentsList(patient).add(appointment);
        UpdateDoctorAppointmentsList(doctor).add(appointment);

        return appointmentRepository.save(appointment);
    }

    // ---------- UPDATE (reschedule/change reason/change doctor) ----------
    @Transactional
    public Appointment updateAppointment(Long appointmentId, UpdateAppointmentRequest req) {
        Appointment a = getById(appointmentId);

        if (req.getAppointmentDate() != null) {
            a.setAppointmentDate(req.getAppointmentDate());
        }
        if (req.getReason() != null) {
            a.setReason(req.getReason());
        }
        if (req.getDoctorId() != null) {
            //Different Doctor
            if (a.getDoctor() == null || !req.getDoctorId().equals(a.getDoctor().getId())) {
                reAssignAppointment(a, req.getDoctorId());
            }
        }
        // Dirty checking will persist at transaction commit
        return a;
    }

    // ---------- REASSIGN (public API) ----------
    @Transactional
    public Appointment reAssignAppointmentToAnotherDoctor(Long appointmentId, Long newDoctorId) {
        Appointment a = getById(appointmentId);
        reAssignAppointment(a, newDoctorId);
        return a;
    }

    // ---------- DELETE ----------
    @Transactional
    public void deleteAppointment(Long id) {
        Appointment a = getById(id);

        // Keep inverse sides clean (optional but good practice)
        Patient p = a.getPatient();
        if (p != null && p.getAppointment() != null) {
            p.getAppointment().remove(a);
        }
        Doctor d = a.getDoctor();
        if (d != null && d.getAppointment() != null) {
            d.getAppointment().remove(a);
        }

        appointmentRepository.delete(a);
    }

    // ---------- Helpers ----------
    private void reAssignAppointment(Appointment appointment, Long newDoctorId) {
        Doctor newDoctor = getDoctorOrThrow(newDoctorId);

        // Remove from old doctor's list
        Doctor oldDoctor = appointment.getDoctor();
        if (oldDoctor != null && oldDoctor.getAppointment() != null) {
            oldDoctor.getAppointment().remove(appointment);
        }

        // Owning side update
        appointment.setDoctor(newDoctor);

        // Add to new doctor's list
        UpdateDoctorAppointmentsList(newDoctor).add(appointment);
    }

    private Patient getPatientOrThrow(Long id) {
        return patientRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Patient not found: " + id));
    }

    private Doctor getDoctorOrThrow(Long id) {
        return doctorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Doctor not found: " + id));
    }

    private List<Appointment> UpdatePatientAppointmentsList(Patient p) {
        if (p.getAppointment() == null) {
            p.setAppointment(new ArrayList<>());
        }
        return p.getAppointment();
    }

    private List<Appointment> UpdateDoctorAppointmentsList(Doctor d) {
        if (d.getAppointment() == null) {
            d.setAppointment(new ArrayList<>());
        }
        return d.getAppointment();
    }
}