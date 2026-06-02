package com.hospital.controller;

import com.hospital.dto.ApiResponse;
import com.hospital.dto.MetaData;
import com.hospital.entity.Doctor;
import com.hospital.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/doctors")
public class DoctorController {

    @Autowired
    private DoctorService service;

    @GetMapping
    public ApiResponse<List<Doctor>> getAllDoctors() {

        List<Doctor> doctors =
                service.getAllDoctors();

        MetaData meta =
                new MetaData(
                        doctors.size(),
                        1
                );

        return new ApiResponse<>(
                "success",
                200,
                doctors,
                meta
        );
    }

    @GetMapping("/{id}")
    public Doctor getDoctorById(
            @PathVariable Long id) {

        return service.getDoctorById(id);
    }

    @PostMapping
    public Doctor createDoctor(
            @RequestBody Doctor doctor) {

        return service.createDoctor(doctor);
    }

    @PutMapping("/{id}")
    public Doctor updateDoctor(
            @PathVariable Long id,
            @RequestBody Doctor doctor) {

        return service.updateDoctor(id, doctor);
    }

    @DeleteMapping("/{id}")
    public void deleteDoctor(
            @PathVariable Long id) {

        service.deleteDoctor(id);
    }
}