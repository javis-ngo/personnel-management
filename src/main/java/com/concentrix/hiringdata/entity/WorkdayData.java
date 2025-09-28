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
@Table(name = "workday_data")
public class WorkdayData {
    @Id
    @Column(name = "employee_id")
    String employeeId;
    String previousPayrollId;
    String firstName;
    String middleName;
    String lastName;
    String fullName;
    String workRelatedStatus;
    String workRelatedExtendedStatus;
    String serviceType;
    String wahHybridPlatform;
    LocalDate originalDateOfHire;
    LocalDate legalEmployerHireDate;
    LocalDate continuousServiceDate;
    LocalDate fixedTermHireEndDate;
    LocalDate contractEndDate;
    String personType;
    String workerCategory;
    String timeType;
    String employeeType;
    LocalDate lastPromotionDate;
    String assignmentCategory;
    String emailWork;
    String businessUnit;
    String jobCode;
    String jobTitle;
    String businessTitle;
    String costCenterId;
    String costCenterName;
    String locationCode;
    String locationName;
    String cnxBu;
    String concentrixLob;
    String process;
    String company;
    String managementLevel;
    String jobLevel;
    String compensationGrade;
    String jobFunctionDescription;
    String jobFamily;
    String msa;
    String msaClient;
    String msaProgram;
    String activityId;
    String supervisorId;
    String supervisorFullName;
    String supervisorEmailId;
    String manager02Id;
    String manager02FullName;
    String manager02EmailId;
    String compCode;
    String city;
    String location;
    String country;
    String employeeStatus;
    String workShift;
    String productionLanguage;
}
