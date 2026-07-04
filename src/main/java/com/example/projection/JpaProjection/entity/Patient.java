package com.example.projection.JpaProjection.entity;

import com.example.projection.JpaProjection.entity.type.BloodGroupType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.CreationTimestamp;
import org.springframework.data.repository.cdi.Eager;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
//@ToString
@Getter
@Setter
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private LocalDateTime birthDate;

    private String email;

    private String gender;

    @Enumerated(value = EnumType.STRING)
    private BloodGroupType bloodGroup;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name= "patient_insurance", unique = true) // owning side
    private Insurance insurance;

    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL) // inverse side
    private Set<Appointment> appointment = new HashSet<>();
}
