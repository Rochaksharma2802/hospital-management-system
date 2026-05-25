package com.HospitalProj.HospitalManagement.repository;

import com.HospitalProj.HospitalManagement.Entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor,Long> {
    boolean existsByEmail(String email);
}
