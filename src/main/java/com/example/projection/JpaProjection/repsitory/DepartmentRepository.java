package com.example.projection.JpaProjection.repsitory;

import com.example.projection.JpaProjection.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}