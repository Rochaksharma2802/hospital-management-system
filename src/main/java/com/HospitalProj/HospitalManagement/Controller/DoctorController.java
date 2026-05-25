package com.HospitalProj.HospitalManagement.Controller;
import com.HospitalProj.HospitalManagement.Entity.Doctor;
import com.HospitalProj.HospitalManagement.Service.DoctorService;
import com.HospitalProj.HospitalManagement.dto.CreateDoctorRequest;
import com.HospitalProj.HospitalManagement.dto.UpdateDoctorRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/doctors")
public class DoctorController {

    private final DoctorService doctorService;
    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    // -------- READ --------
    @GetMapping
    public List<Doctor> getAll() {
        return doctorService.getAll();
    }

    @GetMapping("/{id}")
    public Doctor getById(@PathVariable Long id) {
        return doctorService.getById(id);
    }

    // -------- CREATE --------
    @PostMapping
    public ResponseEntity<Doctor> create(@Valid @RequestBody CreateDoctorRequest req) {
        Doctor saved = doctorService.create(req);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // -------- UPDATE (partial) --------
    @PutMapping("/{id}")
    public Doctor update(@PathVariable Long id,
                         @Valid @RequestBody UpdateDoctorRequest req) {
        return doctorService.update(id, req);
    }


    // -------- DELETE --------
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        doctorService.delete(id);
        return ResponseEntity.noContent().build();
    }
}