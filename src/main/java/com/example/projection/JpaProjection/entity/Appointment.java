package com.example.projection.JpaProjection.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.Fetch;

import javax.print.Doc;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDateTime appointmentTime;

    @Column(length = 500)
    private String reason;

    @ManyToOne// owning side
    @JoinColumn(nullable = false)
//    @ToString.Exclude
//    @JsonIgnore
    private Patient patient;

    @ManyToOne(fetch = FetchType.LAZY) // owning side
    @JoinColumn(nullable = false)
//    @ToString.Exclude
//    @JsonIgnore
    private Doctor doctor;
}
