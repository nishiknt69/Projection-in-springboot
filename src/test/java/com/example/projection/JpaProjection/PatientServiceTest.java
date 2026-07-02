package com.example.projection.JpaProjection;

import com.example.projection.JpaProjection.dto.BloodGroupStats;
import com.example.projection.JpaProjection.dto.CPatientInfo;
import com.example.projection.JpaProjection.dto.IPatientInfo;
import com.example.projection.JpaProjection.repsitory.PatientRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class PatientServiceTest {

    @Autowired
    private PatientRepository patientRepository;

    @Test
    public void testPatient(){
        List<IPatientInfo> patientList = patientRepository.getAllPatientInfo();

//        for(IPatientInfo p : patientList){
//            System.out.println(p);
//        }

        patientList.forEach(p ->
                System.out.println(
                        p.getId() + " " +
                                p.getName() + " " +
                                p.getEmail()
                )
        );
    }

    @Test
    public void testPatientConcrete(){
        List<CPatientInfo> patientList = patientRepository.getAllPatientInfoConcrete();

        for(CPatientInfo p : patientList){
            System.out.println(p);
        }
    }

    @Test
    public void testPatientBloodGroupStats(){
        List<BloodGroupStats> patientList = patientRepository.getBloodGroupStats();

        for(BloodGroupStats p : patientList){
            System.out.println(p);
        }
    }

    @Test
    public void testPatientUpdateName(){
        int rowAffected = patientRepository.updatePatientNameWithId("Nishikant", 1L);
        System.out.println(rowAffected);
    }
}
