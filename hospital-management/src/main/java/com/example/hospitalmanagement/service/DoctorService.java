package com.hospital.service;

import com.hospital.entity.Doctor;
import com.hospital.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorService {

    @Autowired
    private DoctorRepository repository;

    public List<Doctor> getAllDoctors() {
        return repository.findAll();
    }

    public Doctor getDoctorById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Doctor createDoctor(Doctor doctor) {
        return repository.save(doctor);
    }

    public Doctor updateDoctor(Long id, Doctor doctor) {

        Doctor existingDoctor =
                repository.findById(id).orElse(null);

        if (existingDoctor != null) {

            existingDoctor.setName(doctor.getName());

            existingDoctor.setSpecialty(
                    doctor.getSpecialty());

            return repository.save(existingDoctor);
        }

        return null;
    }

    public void deleteDoctor(Long id) {
        repository.deleteById(id);
    }
}