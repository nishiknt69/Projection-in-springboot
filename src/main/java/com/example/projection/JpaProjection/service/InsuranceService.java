package com.example.projection.JpaProjection.service;

import com.example.projection.JpaProjection.entity.Insurance;
import com.example.projection.JpaProjection.entity.Patient;
import com.example.projection.JpaProjection.repsitory.InsuranceRepository;
import com.example.projection.JpaProjection.repsitory.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InsuranceService {

    private final InsuranceRepository insuranceRepository;

    private final PatientRepository patientRepository;

    @Transactional
    public Insurance assignInsuranceToPatient(Insurance insurance, Long patientId){
        Patient patient = patientRepository.findById(patientId).orElseThrow();

        patient.setInsurance(insurance);

        insurance.setPatient(patient); //optional

        return insurance;
    }


}
