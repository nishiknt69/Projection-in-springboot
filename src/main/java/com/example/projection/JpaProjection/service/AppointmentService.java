package com.example.projection.JpaProjection.service;

import com.example.projection.JpaProjection.entity.Appointment;
import com.example.projection.JpaProjection.entity.Doctor;
import com.example.projection.JpaProjection.entity.Patient;
import com.example.projection.JpaProjection.repsitory.AppointmentRepository;
import com.example.projection.JpaProjection.repsitory.DoctorRepository;
import com.example.projection.JpaProjection.repsitory.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;


    @Transactional
    public Appointment createNewAppointment(Appointment appointment, Long doctorId, Long patientId){
        Patient patient = patientRepository.findById(patientId).orElseThrow();
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);

        appointmentRepository.save(appointment);

        return appointment;
    }
}
