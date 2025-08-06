package com.doctorapp.appointment_service.dto;


import lombok.Data;

import java.time.LocalDateTime;

public class AppointmentDto {
    private Long doctorId;
    private Long patientId;
    private LocalDateTime appointmentDate;
    private String symptoms;
    private String status;

    public Long getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(Long doctorId) {
        this.doctorId = doctorId;
    }

    public Long getPatientId() {
        return patientId;
    }

    public void setPatientId(Long patientId) {
        this.patientId = patientId;
    }

    public LocalDateTime getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(LocalDateTime appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public String getSymptoms() {
        return symptoms;
    }

    public void setSymptoms(String symptoms) {
        this.symptoms = symptoms;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public AppointmentDto(Long doctorId, Long patientId, LocalDateTime appointmentDate, String symptoms, String status) {
        this.doctorId = doctorId;
        this.patientId = patientId;
        this.appointmentDate = appointmentDate;
        this.symptoms = symptoms;
        this.status = status;
    }

    public AppointmentDto() {
    }
}