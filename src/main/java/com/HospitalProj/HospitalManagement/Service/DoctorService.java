package com.HospitalProj.HospitalManagement.Service;
import com.HospitalProj.HospitalManagement.Entity.Doctor;
import com.HospitalProj.HospitalManagement.dto.CreateDoctorRequest;
import com.HospitalProj.HospitalManagement.dto.UpdateDoctorRequest;
import com.HospitalProj.HospitalManagement.repository.DoctorRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class DoctorService {

    private final DoctorRepository doctorRepository;

    public DoctorService(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    // ---------- READ ----------
    @Transactional
    public List<Doctor> getAll() {
        return doctorRepository.findAll();
    }

    @Transactional
    public Doctor getById(Long id) {
        return doctorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Doctor not found: " + id));
    }

    // ---------- CREATE ----------
    @Transactional
    public Doctor create(CreateDoctorRequest req) {
        if (req.getEmail() != null && doctorRepository.existsByEmail(req.getEmail())) {
            throw new IllegalArgumentException("Doctor email already exists: " + req.getEmail());
        }
        Doctor d = new Doctor();
        d.setName(req.getName());
        d.setSpecialization(req.getSpecialization());
        d.setEmail(req.getEmail());
        return doctorRepository.save(d);
    }

    // ---------- UPDATE (partial) ----------
    @Transactional
    public Doctor update(Long id, UpdateDoctorRequest req) {
        Doctor d = getById(id);
        if (req.getName() != null) d.setName(req.getName());
        if (req.getSpecialization() != null) d.setSpecialization(req.getSpecialization());
        if (req.getEmail() != null) d.setEmail(req.getEmail());
        return doctorRepository.save(d);
    }


    // ---------- DELETE ----------
    @Transactional
    public void delete(Long id) {
        Doctor d = getById(id);
        doctorRepository.delete(d);
    }
}
