package com.hospital.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/doctors")
public class AppointmentController {

    @GetMapping("/{doctorId}/appointments")
    public String getAppointmentsByDoctor(
            @PathVariable Long doctorId) {

        return "Danh sach lich hen cua bac si: " + doctorId;
    }
}