package com.doctorapp.appointment_service.controller;


import com.doctorapp.appointment_service.dto.AppointmentDto;
import com.doctorapp.appointment_service.entity.Appointment;
import com.doctorapp.appointment_service.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointment")
public class AppointmentController {

    @Autowired
    private AppointmentService service;

    @PostMapping("/book")
    public Appointment book(@RequestBody AppointmentDto dto) {
        return service.book(dto);
    }

    @GetMapping
    public List<Appointment> all() {
        return service.all();
    }

    @GetMapping("/{id}")
    public Appointment getById(@PathVariable Long id) {
        return service.getById(id).orElseThrow(() -> new RuntimeException("Appointment not found"));
    }

    @GetMapping("/doctor/{doctorId}")
    public List<Appointment> getByDoctor(@PathVariable Long doctorId) {
        return service.getByDoctor(doctorId);
    }

    @GetMapping("/patient/{patientId}")
    public List<Appointment> getByPatient(@PathVariable Long patientId) {
        return service.getByPatient(patientId);
    }
}
