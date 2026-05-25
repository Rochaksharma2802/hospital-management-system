package com.HospitalProj.HospitalManagement.repository;

import com.HospitalProj.HospitalManagement.Entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRespository extends JpaRepository<Department,Long> {
}
