package com.HospitalProj.HospitalManagement.Entity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table
@Data
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(length = 100)
    private String specialization;

    @Column(nullable = false, unique = true, length = 100)
    private String email;


    @OneToMany(mappedBy = "doctor")
    @JsonManagedReference("doctor-appointments")
    private List<Appointment> appointment = new ArrayList<>();

    @JsonIgnore
    @ManyToMany(mappedBy = "doctors")
    private Set<Department> departments = new HashSet<>();
}
