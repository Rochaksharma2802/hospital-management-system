package com.HospitalProj.HospitalManagement.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false)
    private LocalDateTime appointmentDate;

    @Column(length = 500)
    private String reason;

    //In ManyToOne side most of the times we don't define cascading

    //Any changes made to appointment side won't be propogated to patient and
    //doctor table because no cascade type is specified

    @ManyToOne
    @ToString.Exclude
    @JsonBackReference("patient-appointments")
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;



    @ManyToOne
    @ToString.Exclude
    @JsonBackReference("doctor-appointments")
    @JoinColumn(name = "doctor_id", nullable = false)
    private Doctor doctor;



}
