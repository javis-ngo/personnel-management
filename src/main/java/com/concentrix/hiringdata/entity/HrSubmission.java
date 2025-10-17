package com.concentrix.hiringdata.entity;

import com.concentrix.hiringdata.dto.request.HrSubmissionRequest;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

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

    public static HrSubmission toHrSubmission(HrSubmissionRequest hrSubmissionRequest) {
        return HrSubmission.builder()
                .workdayId(UUID.randomUUID().toString())
                .hireDate(hrSubmissionRequest.getHireDate())
                .gender(hrSubmissionRequest.getGender())
                .dob(hrSubmissionRequest.getDob())
                .maritalStatus(hrSubmissionRequest.getMaritalStatus())
                .phoneType(hrSubmissionRequest.getPhoneType())
                .phoneNumber(hrSubmissionRequest.getPhoneNumber())
                .emailType(hrSubmissionRequest.getEmailType())
                .homeEmailAddress(hrSubmissionRequest.getHomeEmailAddress())
                .reason(hrSubmissionRequest.getReason())
                .employeeType(hrSubmissionRequest.getEmployeeType())
                .jobProfile(hrSubmissionRequest.getJobProfile())
                .timeType(hrSubmissionRequest.getTimeType())
                .location(hrSubmissionRequest.getLocation())
                .payRateType(hrSubmissionRequest.getPayRateType())
                .legalEntity(hrSubmissionRequest.getLegislationCode())
                .careerLevel(hrSubmissionRequest.getCareerLevel())
                .legislationCode(hrSubmissionRequest.getLegislationCode())
                .complexityAllowance(hrSubmissionRequest.getComplexityAllowance())
                .kpiIncentive(hrSubmissionRequest.getKpiIncentive())
                .recruiterName(hrSubmissionRequest.getRecruiterName())
                .requisitionNo(hrSubmissionRequest.getRequisitionNo())
                .build();
    }
}
