package com.concentrix.hiringdata.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Builder
@Table(name = "ps_submissions")
public class PsSubmission {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String pic; // PIC
    String entities; // Entities
    String employeeId; // EID
    LocalDate dateOfJoining; // DOJ
    LocalDate lwdOnWorkday; // LWD ON WD
    LocalDate lwdActual; // LWD ACTUAL
    String careerLevel; // CAREER LEVEL
    String dependentPerson; // Dependent person
    String supervisor; // SUPERVISOR
    String remark; // REMARK
    @OneToOne
    HrSubmission hrSubmission;
}
