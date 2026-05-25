package com.HospitalProj.HospitalManagement.repository;

import com.HospitalProj.HospitalManagement.Entity.Patient;
import com.HospitalProj.HospitalManagement.dto.BloodGroupCountResponseEntity;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

    public Patient findByName(String name);
    Patient findByDateOfBirthOrEmail(LocalDate dateOfBirth, String email);

     List<Patient>findByDateOfBirthBetween(LocalDate start, LocalDate end);

     List<Patient>findByNameContainingOrderByIdDesc(String name);

    @Query("SELECT p FROM Patient p WHERE p.Bloodgrp = ?1 ")
    List<Patient> findByBloodGrp(@Param("Bloodgrp") String Bloodgrp);

    @Query("SELECT p FROM Patient p WHERE p.dateOfBirth > :BirthDate")
    List<Patient> findByBornAfterDate(@Param("BirthDate") LocalDate dateOfBirth);

    @Query("SELECT new com.HospitalProj.HospitalManagement.dto.BloodGroupCountResponseEntity(p.Bloodgrp,count(p))FROM Patient p GROUP BY p.Bloodgrp")
//    List<Object[]> countEachBloodGrpType();
    List<BloodGroupCountResponseEntity> countEachBloodGroupType();

//    PAGINATION CONCEPT
    @Query(value = "SELECT * from patient", nativeQuery = true)
    Page<Patient> findAllPatient(Pageable pageable);

    //FOR UPDATING ANY RECORD

    @Transactional// it is required for update queries
    @Modifying
    @Query("UPDATE Patient p SET p.name =:name WHERE p.id = :id ")
    int updateNameWithId(@Param("name") String name, @Param("id") Long id);
}


