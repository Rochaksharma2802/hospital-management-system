package com.HospitalProj.HospitalManagement.repository;

import com.HospitalProj.HospitalManagement.Entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
}