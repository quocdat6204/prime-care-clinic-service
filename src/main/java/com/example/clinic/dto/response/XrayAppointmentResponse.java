package com.example.clinic.dto.response;
import com.example.clinic.util.AppointmentStatus;
import java.time.LocalDate;
public record XrayAppointmentResponse(Long appointmentId, Long doctorId,
        String doctorName, LocalDate examDate, AppointmentStatus status) {}
