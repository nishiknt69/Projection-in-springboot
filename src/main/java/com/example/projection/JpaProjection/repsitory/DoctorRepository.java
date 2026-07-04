package com.example.projection.JpaProjection.repsitory;

import com.example.projection.JpaProjection.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}