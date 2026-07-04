package com.example.projection.JpaProjection;

import com.example.projection.JpaProjection.entity.Appointment;
import com.example.projection.JpaProjection.entity.Insurance;
import com.example.projection.JpaProjection.service.AppointmentService;
import com.example.projection.JpaProjection.service.InsuranceService;
import com.example.projection.JpaProjection.service.PatientService;
import org.hibernate.engine.spi.ActionQueue;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.LocalDateTime;

@SpringBootTest
public class InsuranceTest {

    @Autowired
    private InsuranceService insuranceService;

    @Autowired
    private AppointmentService appointmentService;

    @Autowired
    private PatientService patientService;

    @Test
    public void testAssignInsuranceToPatient(){
        Insurance insurance = Insurance.builder()
                .provider("HDFC Ergo")
                .policyNumber("HDFC_236")
                .validUntil(LocalDate.of(2030, 1,1))
                .build();

        var updatedInsurance = insuranceService.assignInsuranceToPatient(insurance, 1L);

        System.out.println(updatedInsurance);

        patientService.deletePatient(1L);
    }

    @Test
    public void testCreateAppointment(){
        Appointment appointment = Appointment.builder()
                .appointmentTime(LocalDateTime.of(2026, 07, 10, 0, 0, 0))
                .reason("Cold and Cough")
                .build();

        var updatedAppointment = appointmentService.createNewAppointment(appointment, 2L, 3L);

        System.out.println(updatedAppointment);

        patientService.deletePatient(2L);
    }
}
