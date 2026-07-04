package com.example.projection.JpaProjection.repsitory;

import com.example.projection.JpaProjection.entity.Insurance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InsuranceRepository extends JpaRepository<Insurance, Long> {
}