package com.concentrix.hiringdata.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Builder
@Table(name = "hr_submissions")
public class HrSubmission {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String workdayId;
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "employee_id", referencedColumnName = "employee_id")
    WorkdayData workday;
    LocalDate hireDate;
    String gender;
    LocalDate dob;
    String maritalStatus;
    String phoneType;
    String phoneNumber;
    String emailType; //Todo Enum
    String homeEmailAddress;
    String reason;
    String employeeType; //Todo Enum
    String jobProfile;
    String timeType; //Todo Enum
    String location;
    String payRateType; //Todo Enum
    String legalEntity;
    String careerLevel; //Todo Enum
    String legislationCode; //Todo Enum

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "national_id", referencedColumnName = "national_id")
    LineupData lineup;

    LocalDate startDate;
    LocalDate endDate;
    Double basePay;
    Double positionAllowance;
    Double mealAllowanceMonthly;
    Double languageAllowance;
    Double complexityAllowance;
    Double kpiIncentive;
    String recruiterName;
    String requisitionNo;

    LocalDateTime createdAt;
    LocalDateTime updatedAt;

    @ManyToOne
    @JoinColumn(name = "create_by")
    Account createdBy;

    @ManyToOne
    @JoinColumn(name = "update_by")
    Account updatedBy;

    @PrePersist
    private void prePersist() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    private void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}
