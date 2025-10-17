package com.concentrix.hiringdata.dto.request;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class HrSubmissionRequest {
    String workdayId;
    String employeeId;
    LocalDate hireDate;
    String gender;
    LocalDate dob;
    String maritalStatus;
    String lastName;
    String middleName;
    String firstName;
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
    String nationalId;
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
}
