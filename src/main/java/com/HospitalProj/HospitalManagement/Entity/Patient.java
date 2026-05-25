package com.HospitalProj.HospitalManagement.Entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@JsonIgnoreProperties({"insurance"})
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false,length = 40)//This will ensure every entry has a name
    private String name;

    private LocalDate dateOfBirth;

    private String email;

//    @Column(unique = true), If you want to declare just one column as unique
    //you can just use this,
    private String gender;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;//will insert the local time at which the
    //record was inserted

    private String Bloodgrp;

    //This is a unidirectional mapping, you can retrieve insurance using
    //patient_id but for opposite you have to define a bidirectional mapping also

//    @OneToOne(cascade = {CascadeType.ALL}, orphanRemoval = true, fetch = FetchType.EAGER)
    //Persist when any operation i s
    @OneToOne(cascade = {CascadeType.ALL}, orphanRemoval = true, fetch = FetchType.LAZY)
    //performed for the first time, and Merge when updation is happening
//    @JoinColumn(name = "patient_insurance_id"), wherever join column is there
    // that table owns the Foreign Key
    @ToString.Exclude
    private Insurance insurance;

//    @OneToMany(mappedBy = "patient", cascade ={CascadeType.REMOVE},orphanRemoval = true, fetch = FetchType.EAGER)

    @OneToMany(mappedBy = "patient", cascade = {CascadeType.REMOVE}, orphanRemoval = true, fetch = FetchType.LAZY)
    @JsonManagedReference("patient-appointments")
    private List<Appointment> appointment;




}



//@Table(
//        name="patient_Table",
//        uniqueConstraints ={
//                @UniqueConstraint(name="unique_patient_email", columnNames = {"email"}),
//                @UniqueConstraint(name="unique_patient_name_birthDate", columnNames ={"name","dateOfBirth"})
//        },
//        indexes = {
//                @Index(name="idx_patient_birth_date", columnList = "dateOfBirth")
//        }
//)


//Suppose we do patient.getAppointment().remove(appointment);
//This will remove that specific appointment from the list that Patient entity has
//but that appointment record is still their in the appointment table, which does
//not have any associated patient basically an Orphan, to remove any child(appointment)
//without a parent class, we use orphanRemoval = true