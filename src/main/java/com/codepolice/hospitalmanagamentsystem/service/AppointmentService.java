package com.codepolice.hospitalmanagamentsystem.service;


import com.codepolice.hospitalmanagamentsystem.Enum.Status;
import com.codepolice.hospitalmanagamentsystem.entity.Appointment;
import com.codepolice.hospitalmanagamentsystem.entity.Doctor;
import com.codepolice.hospitalmanagamentsystem.entity.Patient;
import com.codepolice.hospitalmanagamentsystem.repository.AppointmentRepo;
import com.codepolice.hospitalmanagamentsystem.repository.DoctorRepo;
import com.codepolice.hospitalmanagamentsystem.repository.PatientRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@Transactional
public class AppointmentService {

    private AppointmentRepo appointmentRepository;

    private DoctorRepo doctorRepository;

    private PatientRepo patientRepository;

    public void createAppointment(Long doctorId, Long patientId, LocalDateTime dateTime) {
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();
        Patient patient = patientRepository.findById(patientId).orElseThrow();

        Appointment appointment = new Appointment();
        appointment.setDoctor(doctor);
        appointment.setPatient(patient);
        appointment.setDate(dateTime);
        appointment.setStatus(Status.SCHEDULED);

        appointmentRepository.save(appointment);
    }

    public void cancelAppointment(Long appointmentId) {
        Appointment appointment = appointmentRepository.findById(appointmentId).orElseThrow();
        appointment.setStatus(Status.CANCELLED);

    }

    public void deleteDoctor(Long doctorId) {
        doctorRepository.deleteById(doctorId);
    }
}
