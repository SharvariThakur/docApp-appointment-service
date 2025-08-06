package com.doctorapp.appointment_service.service;

import com.doctorapp.appointment_service.dto.AppointmentDto;
import com.doctorapp.appointment_service.entity.Appointment;
import com.doctorapp.appointment_service.repositorty.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository repo;
    @Autowired
    private KafkaProducerService producerService;

    public Appointment book(AppointmentDto dto) {
        Appointment a = new Appointment(null, dto.getDoctorId(), dto.getPatientId(), dto.getAppointmentDate(), dto.getSymptoms(), dto.getStatus());
        producerService.sendAppointmentBookedMessage("Appointment booked for doctorId=1");
        return repo.save(a);
    }

    public List<Appointment> all() {
        return repo.findAll();
    }

    public Optional<Appointment> getById(Long id) {
        return repo.findById(id);
    }

    public List<Appointment> getByDoctor(Long doctorId) {
        return repo.findByDoctorId(doctorId);
    }

    public List<Appointment> getByPatient(Long patientId) {
        return repo.findByPatientId(patientId);
    }
}
