package com.concentrix.hiringdata.util;

import com.concentrix.hiringdata.entity.LineupData;
import com.concentrix.hiringdata.entity.PsSubmission;
import com.concentrix.hiringdata.entity.WorkdayData;
import lombok.extern.slf4j.Slf4j;

import java.time.LocalDate;
import java.util.Map;

/**
 * Demo class để test các mapping functions
 */
@Slf4j
public class EntityMappingDemo {

    public static void main(String[] args) {
        // Tạo sample data
        LineupData lineupData = createSampleLineupData();
        WorkdayData workdayData = createSampleWorkdayData();
        PsSubmission psSubmission = createSamplePsSubmission();

        // Demo mapping
        demoMappings(lineupData, workdayData, psSubmission);
    }

    private static LineupData createSampleLineupData() {
        return LineupData.builder()
                .nationalId("123456789")
                .fullName("Nguyễn Văn A")
                .phone("0123456789")
                .email("nguyenvana@email.com")
                .gender("Nam")
                .maritalStatus("Độc thân")
                .dob(LocalDate.of(1990, 1, 1))
                .permanentAddress("123 Đường ABC, Quận 1, TP.HCM")
                .temporaryResidenceAddress("456 Đường XYZ, Quận 2, TP.HCM")
                .educationLevel("Đại học")
                .workExperience("3 năm")
                .recruitmentSource("Website")
                .project("Project Alpha")
                .position("Developer")
                .identityCardIssueDate(LocalDate.of(2020, 1, 1))
                .identityCardIssuePlace("Công an TP.HCM")
                .placeOfBirth("TP.HCM")
                .ethnicity("Kinh")
                .socialInsuranceNumber("1234567890")
                .taxIdentificationNumber("1234567890")
                .bankAccountNumber("1234567890")
                .bankName("Vietcombank")
                .emergencyContactPhone("0987654321")
                .submittedAt(LocalDate.now())
                .build();
    }

    private static WorkdayData createSampleWorkdayData() {
        return WorkdayData.builder()
                .employeeId("EMP001")
                .fullName("Nguyễn Văn A")
                .emailWork("nguyenvana@concentrix.com")
                .jobTitle("Senior Developer")
                .businessTitle("Senior Developer")
                .process("Project Alpha")
                .businessUnit("IT Department")
                .location("TP.HCM")
                .city("Quận 1")
                .supervisorFullName("Trần Thị B")
                .workRelatedStatus("ACTIVE")
                .employeeStatus("ACTIVE")
                .personType("EMPLOYEE")
                .timeType("FULL_TIME")
                .employeeType("REGULAR")
                .build();
    }

    private static PsSubmission createSamplePsSubmission() {
        return PsSubmission.builder()
                .id(1L)
                .pic("HR001")
                .entities("Concentrix Vietnam")
                .employeeId("EMP001")
                .employeeFullNameEn("Nguyen Van A")
                .employeeFullNameVn("Nguyễn Văn A")
                .dateOfJoining(LocalDate.of(2023, 1, 1))
                .project("Project Alpha")
                .businessTitleEn("Senior Developer")
                .businessTitleVn("Lập trình viên cấp cao")
                .gender("Nam")
                .dateOfBirth(LocalDate.of(1990, 1, 1))
                .ethnicity("Kinh")
                .birthPlace("TP.HCM")
                .nationality("Vietnamese")
                .idCard("123456789")
                .issuedDate(LocalDate.of(2020, 1, 1))
                .issuedPlace("Công an TP.HCM")
                .permanentAddress("123 Đường ABC, Quận 1, TP.HCM")
                .temporaryAddress("456 Đường XYZ, Quận 2, TP.HCM")
                .education("Đại học")
                .maritalStatus("Độc thân")
                .mobilePhoneNumber("0123456789")
                .cnxEmail("nguyenvana@concentrix.com")
                .personalEmail("nguyenvana@email.com")
                .emergencyContact("0987654321")
                .socialInsuranceNumber("1234567890")
                .bankAccount("1234567890")
                .bankName("Vietcombank")
                .supervisor("Trần Thị B")
                .build();
    }

    private static void demoMappings(LineupData lineupData, WorkdayData workdayData, PsSubmission psSubmission) {
        log.info("=== DEMO ENTITY MAPPINGS ===");

        // 1. LineupData -> WorkdayData
        log.info("\n1. LineupData -> WorkdayData:");
        WorkdayData mappedWorkday = EntityMapper.lineupToWorkday(lineupData);
        log.info("Mapped WorkdayData: {}", mappedWorkday);

        // 2. WorkdayData -> PsSubmission
        log.info("\n2. WorkdayData -> PsSubmission:");
        PsSubmission mappedPsSubmission = EntityMapper.workdayToPsSubmission(workdayData);
        log.info("Mapped PsSubmission: {}", mappedPsSubmission);

        // 3. LineupData -> PsSubmission (trực tiếp)
        log.info("\n3. LineupData -> PsSubmission (trực tiếp):");
        PsSubmission mappedPsSubmissionDirect = EntityMapper.lineupToPsSubmission(lineupData);
        log.info("Mapped PsSubmission: {}", mappedPsSubmissionDirect);

        // 4. PsSubmission -> LineupData (ngược)
        log.info("\n4. PsSubmission -> LineupData (ngược):");
        LineupData mappedLineup = EntityMapper.psSubmissionToLineup(psSubmission);
        log.info("Mapped LineupData: {}", mappedLineup);

        // 5. WorkdayData -> LineupData (ngược)
        log.info("\n5. WorkdayData -> LineupData (ngược):");
        LineupData mappedLineupFromWorkday = EntityMapper.workdayToLineup(workdayData);
        log.info("Mapped LineupData: {}", mappedLineupFromWorkday);

        // 6. PsSubmission -> WorkdayData (ngược)
        log.info("\n6. PsSubmission -> WorkdayData (ngược):");
        WorkdayData mappedWorkdayFromPs = EntityMapper.psSubmissionToWorkday(psSubmission);
        log.info("Mapped WorkdayData: {}", mappedWorkdayFromPs);

        // 7. Demo field mappings
        log.info("\n7. Field Mappings:");
        demoFieldMappings();

        // 8. Demo common fields
        log.info("\n8. Common Fields:");
        demoCommonFields();
    }

    private static void demoFieldMappings() {
        log.info("LineupData -> WorkdayData mapping:");
        Map<String, String> lineupToWorkday = EntityFieldMapper.lineupToWorkdayMapping();
        lineupToWorkday.forEach((source, target) -> 
            log.info("  {} -> {}", source, target));

        log.info("\nWorkdayData -> PsSubmission mapping:");
        Map<String, String> workdayToPs = EntityFieldMapper.workdayToPsSubmissionMapping();
        workdayToPs.forEach((source, target) -> 
            log.info("  {} -> {}", source, target));

        log.info("\nLineupData -> PsSubmission mapping:");
        Map<String, String> lineupToPs = EntityFieldMapper.lineupToPsSubmissionMapping();
        lineupToPs.forEach((source, target) -> 
            log.info("  {} -> {}", source, target));
    }

    private static void demoCommonFields() {
        Map<String, String[]> commonFields = EntityFieldMapper.getCommonFields();
        log.info("Common fields across all entities:");
        commonFields.forEach((fieldName, fieldValues) -> {
            log.info("  {}: LineupData={}, WorkdayData={}, PsSubmission={}", 
                fieldName, fieldValues[0], fieldValues[1], fieldValues[2]);
        });

        log.info("\nLineupData only fields: {}", 
            String.join(", ", EntityFieldMapper.getLineupDataOnlyFields()));

        log.info("\nWorkdayData only fields: {}", 
            String.join(", ", EntityFieldMapper.getWorkdayDataOnlyFields()));

        log.info("\nPsSubmission only fields: {}", 
            String.join(", ", EntityFieldMapper.getPsSubmissionOnlyFields()));
    }
}
