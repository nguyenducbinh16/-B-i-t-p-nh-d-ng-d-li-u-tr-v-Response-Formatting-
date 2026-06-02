package com.hospital.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/patients")
public class PrescriptionController {

    @GetMapping("/{patientId}/prescriptions/{prescriptionId}")
    public String getPrescription(
            @PathVariable Long patientId,
            @PathVariable Long prescriptionId) {

        return "Don thuoc "
                + prescriptionId
                + " cua benh nhan "
                + patientId;
    }

    @PostMapping("/{patientId}/prescriptions")
    public String createPrescription(
            @PathVariable Long patientId) {

        return "Them don thuoc moi cho benh nhan "
                + patientId;
    }
}