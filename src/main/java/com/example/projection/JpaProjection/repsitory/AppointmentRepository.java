package com.example.projection.JpaProjection.repsitory;

import com.example.projection.JpaProjection.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
}