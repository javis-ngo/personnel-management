package com.concentrix.hiringdata.dto.response;

import com.concentrix.hiringdata.entity.HrSubmission;
import com.concentrix.hiringdata.entity.LineupData;
import com.concentrix.hiringdata.entity.WorkdayData;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class HrSubmissionResponse {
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

    public static HrSubmissionResponse toHrSubmissionResponse(HrSubmission hrSubmission) {
        LineupData lineupData = hrSubmission.getLineup();
        WorkdayData workdayData = hrSubmission.getWorkday();
        return HrSubmissionResponse.builder()
                .workdayId(hrSubmission.getWorkdayId())
                .employeeId(workdayData.getEmployeeId())
                .hireDate(hrSubmission.getHireDate())
                .gender(hrSubmission.getGender())
                .dob(hrSubmission.getDob())
                .maritalStatus(hrSubmission.getMaritalStatus())
                .lastName(workdayData.getLastName())
                .middleName(workdayData.getMiddleName())
                .firstName(workdayData.getFirstName())
                .phoneType(hrSubmission.getPhoneType())
                .phoneNumber(hrSubmission.getPhoneNumber())
                .emailType(hrSubmission.getEmailType())
                .homeEmailAddress(hrSubmission.getHomeEmailAddress())
                .reason(hrSubmission.getReason())
                .employeeType(hrSubmission.getEmployeeType())
                .jobProfile(hrSubmission.getJobProfile())
                .timeType(hrSubmission.getTimeType())
                .location(hrSubmission.getLocation())
                .payRateType(hrSubmission.getPayRateType())
                .legalEntity(hrSubmission.getLegislationCode())
                .careerLevel(hrSubmission.getCareerLevel())
                .legislationCode(hrSubmission.getLegislationCode())
                .nationalId(lineupData.getNationalId())
                .startDate(hrSubmission.getStartDate())
                .endDate(hrSubmission.getEndDate())
                .basePay(hrSubmission.getBasePay())
                .positionAllowance(hrSubmission.getPositionAllowance())
                .mealAllowanceMonthly(hrSubmission.getMealAllowanceMonthly())
                .languageAllowance(hrSubmission.getLanguageAllowance())
                .complexityAllowance(hrSubmission.getComplexityAllowance())
                .kpiIncentive(hrSubmission.getKpiIncentive())
                .recruiterName(hrSubmission.getRecruiterName())
                .requisitionNo(hrSubmission.getRequisitionNo())
                .build();
    }
}
