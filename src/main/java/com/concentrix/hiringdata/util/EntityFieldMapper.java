package com.concentrix.hiringdata.util;

import com.concentrix.hiringdata.entity.LineupData;
import com.concentrix.hiringdata.entity.PsSubmission;
import com.concentrix.hiringdata.entity.WorkdayData;
import lombok.experimental.UtilityClass;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

/**
 * Utility class để map các field tương đồng giữa các entity
 * LineupData (Ứng viên) -> WorkdayData (Nhân viên) -> PsSubmission (Submission)
 */
@UtilityClass
public class EntityFieldMapper {

    /**
     * Map từ LineupData sang WorkdayData
     */
    public static Map<String, String> lineupToWorkdayMapping() {
        Map<String, String> mapping = new HashMap<>();
        
        // Thông tin cá nhân cơ bản
        mapping.put("fullName", "fullName");
        mapping.put("email", "emailWork");
        mapping.put("phone", "phone"); // WorkdayData không có phone field
        
        // Thông tin công việc
        mapping.put("project", "process"); // LineupData.project -> WorkdayData.process
        mapping.put("position", "jobTitle"); // LineupData.position -> WorkdayData.jobTitle
        
        // Thông tin địa chỉ
        mapping.put("permanentAddress", "location"); // LineupData.permanentAddress -> WorkdayData.location
        mapping.put("temporaryResidenceAddress", "city"); // LineupData.temporaryResidenceAddress -> WorkdayData.city
        
        // Thông tin tài chính
        mapping.put("bankAccountNumber", "bankAccount"); // WorkdayData không có bank fields
        mapping.put("bankName", "bankName"); // WorkdayData không có bank fields
        
        return mapping;
    }

    /**
     * Map từ WorkdayData sang PsSubmission
     */
    public static Map<String, String> workdayToPsSubmissionMapping() {
        Map<String, String> mapping = new HashMap<>();
        
        // Thông tin cá nhân
        mapping.put("employeeId", "employeeId");
        mapping.put("fullName", "employeeFullNameEn"); // WorkdayData.fullName -> PsSubmission.employeeFullNameEn
        mapping.put("emailWork", "cnxEmail"); // WorkdayData.emailWork -> PsSubmission.cnxEmail
        
        // Thông tin công việc
        mapping.put("jobTitle", "businessTitleEn"); // WorkdayData.jobTitle -> PsSubmission.businessTitleEn
        mapping.put("businessTitle", "businessTitleVn"); // WorkdayData.businessTitle -> PsSubmission.businessTitleVn
        mapping.put("process", "project"); // WorkdayData.process -> PsSubmission.project
        
        // Thông tin tổ chức
        mapping.put("businessUnit", "entities"); // WorkdayData.businessUnit -> PsSubmission.entities
        mapping.put("supervisorFullName", "supervisor"); // WorkdayData.supervisorFullName -> PsSubmission.supervisor
        
        // Thông tin địa chỉ
        mapping.put("location", "permanentAddress"); // WorkdayData.location -> PsSubmission.permanentAddress
        mapping.put("city", "temporaryAddress"); // WorkdayData.city -> PsSubmission.temporaryAddress
        
        return mapping;
    }

    /**
     * Map từ LineupData sang PsSubmission (trực tiếp)
     */
    public static Map<String, String> lineupToPsSubmissionMapping() {
        Map<String, String> mapping = new HashMap<>();
        
        // Thông tin cá nhân
        mapping.put("nationalId", "idCard"); // LineupData.nationalId -> PsSubmission.idCard
        mapping.put("fullName", "employeeFullNameVn"); // LineupData.fullName -> PsSubmission.employeeFullNameVn
        mapping.put("email", "personalEmail"); // LineupData.email -> PsSubmission.personalEmail
        mapping.put("phone", "mobilePhoneNumber"); // LineupData.phone -> PsSubmission.mobilePhoneNumber
        mapping.put("gender", "gender");
        mapping.put("dob", "dateOfBirth"); // LineupData.dob -> PsSubmission.dateOfBirth
        mapping.put("maritalStatus", "maritalStatus");
        
        // Thông tin địa chỉ
        mapping.put("permanentAddress", "permanentAddress");
        mapping.put("temporaryResidenceAddress", "temporaryAddress");
        mapping.put("placeOfBirth", "birthPlace"); // LineupData.placeOfBirth -> PsSubmission.birthPlace
        mapping.put("ethnicity", "ethnicity");
        
        // Thông tin công việc
        mapping.put("project", "project");
        mapping.put("position", "businessTitleVn"); // LineupData.position -> PsSubmission.businessTitleVn
        
        // Thông tin tài chính
        mapping.put("bankAccountNumber", "bankAccount");
        mapping.put("bankName", "bankName");
        
        // Thông tin gia đình
        mapping.put("emergencyContactPhone", "emergencyContact"); // LineupData.emergencyContactPhone -> PsSubmission.emergencyContact
        
        // Thông tin giáo dục
        mapping.put("educationLevel", "education"); // LineupData.educationLevel -> PsSubmission.education
        mapping.put("graduatedSchoolName", "graduatedSchoolName"); // PsSubmission không có field này
        
        // Thông tin CMND/CCCD
        mapping.put("identityCardIssueDate", "issuedDate"); // LineupData.identityCardIssueDate -> PsSubmission.issuedDate
        mapping.put("identityCardIssuePlace", "issuedPlace"); // LineupData.identityCardIssuePlace -> PsSubmission.issuedPlace
        mapping.put("oldIdentityCardNumber", "oldIdCardNumber"); // LineupData.oldIdentityCardNumber -> PsSubmission.oldIdCardNumber
        
        // Thông tin bảo hiểm
        mapping.put("socialInsuranceNumber", "socialInsuranceNumber");
        mapping.put("taxIdentificationNumber", "personalTaxCode"); // LineupData.taxIdentificationNumber -> PsSubmission.personalTaxCode
        mapping.put("preferredHealthInsuranceHospital", "hospitalName"); // LineupData.preferredHealthInsuranceHospital -> PsSubmission.hospitalName
        
        return mapping;
    }

    /**
     * Map ngược từ PsSubmission sang LineupData
     */
    public static Map<String, String> psSubmissionToLineupMapping() {
        Map<String, String> mapping = new HashMap<>();
        
        // Thông tin cá nhân
        mapping.put("idCard", "nationalId"); // PsSubmission.idCard -> LineupData.nationalId
        mapping.put("employeeFullNameVn", "fullName"); // PsSubmission.employeeFullNameVn -> LineupData.fullName
        mapping.put("personalEmail", "email"); // PsSubmission.personalEmail -> LineupData.email
        mapping.put("mobilePhoneNumber", "phone"); // PsSubmission.mobilePhoneNumber -> LineupData.phone
        mapping.put("gender", "gender");
        mapping.put("dateOfBirth", "dob"); // PsSubmission.dateOfBirth -> LineupData.dob
        mapping.put("maritalStatus", "maritalStatus");
        
        // Thông tin địa chỉ
        mapping.put("permanentAddress", "permanentAddress");
        mapping.put("temporaryAddress", "temporaryResidenceAddress");
        mapping.put("birthPlace", "placeOfBirth"); // PsSubmission.birthPlace -> LineupData.placeOfBirth
        mapping.put("ethnicity", "ethnicity");
        
        // Thông tin công việc
        mapping.put("project", "project");
        mapping.put("businessTitleVn", "position"); // PsSubmission.businessTitleVn -> LineupData.position
        
        // Thông tin tài chính
        mapping.put("bankAccount", "bankAccountNumber");
        mapping.put("bankName", "bankName");
        
        // Thông tin gia đình
        mapping.put("emergencyContact", "emergencyContactPhone"); // PsSubmission.emergencyContact -> LineupData.emergencyContactPhone
        
        // Thông tin giáo dục
        mapping.put("education", "educationLevel"); // PsSubmission.education -> LineupData.educationLevel
        
        // Thông tin CMND/CCCD
        mapping.put("issuedDate", "identityCardIssueDate"); // PsSubmission.issuedDate -> LineupData.identityCardIssueDate
        mapping.put("issuedPlace", "identityCardIssuePlace"); // PsSubmission.issuedPlace -> LineupData.identityCardIssuePlace
        mapping.put("oldIdCardNumber", "oldIdentityCardNumber"); // PsSubmission.oldIdCardNumber -> LineupData.oldIdentityCardNumber
        
        // Thông tin bảo hiểm
        mapping.put("socialInsuranceNumber", "socialInsuranceNumber");
        mapping.put("personalTaxCode", "taxIdentificationNumber"); // PsSubmission.personalTaxCode -> LineupData.taxIdentificationNumber
        mapping.put("hospitalName", "preferredHealthInsuranceHospital"); // PsSubmission.hospitalName -> LineupData.preferredHealthInsuranceHospital
        
        return mapping;
    }

    /**
     * Map ngược từ WorkdayData sang LineupData
     */
    public static Map<String, String> workdayToLineupMapping() {
        Map<String, String> mapping = new HashMap<>();
        
        // Thông tin cá nhân
        mapping.put("fullName", "fullName");
        mapping.put("emailWork", "email"); // WorkdayData.emailWork -> LineupData.email
        
        // Thông tin công việc
        mapping.put("process", "project"); // WorkdayData.process -> LineupData.project
        mapping.put("jobTitle", "position"); // WorkdayData.jobTitle -> LineupData.position
        
        // Thông tin địa chỉ
        mapping.put("location", "permanentAddress"); // WorkdayData.location -> LineupData.permanentAddress
        mapping.put("city", "temporaryResidenceAddress"); // WorkdayData.city -> LineupData.temporaryResidenceAddress
        
        return mapping;
    }

    /**
     * Map ngược từ PsSubmission sang WorkdayData
     */
    public static Map<String, String> psSubmissionToWorkdayMapping() {
        Map<String, String> mapping = new HashMap<>();
        
        // Thông tin cá nhân
        mapping.put("employeeId", "employeeId");
        mapping.put("employeeFullNameEn", "fullName"); // PsSubmission.employeeFullNameEn -> WorkdayData.fullName
        mapping.put("cnxEmail", "emailWork"); // PsSubmission.cnxEmail -> WorkdayData.emailWork
        
        // Thông tin công việc
        mapping.put("businessTitleEn", "jobTitle"); // PsSubmission.businessTitleEn -> WorkdayData.jobTitle
        mapping.put("businessTitleVn", "businessTitle"); // PsSubmission.businessTitleVn -> WorkdayData.businessTitle
        mapping.put("project", "process"); // PsSubmission.project -> WorkdayData.process
        
        // Thông tin tổ chức
        mapping.put("entities", "businessUnit"); // PsSubmission.entities -> WorkdayData.businessUnit
        mapping.put("supervisor", "supervisorFullName"); // PsSubmission.supervisor -> WorkdayData.supervisorFullName
        
        // Thông tin địa chỉ
        mapping.put("permanentAddress", "location"); // PsSubmission.permanentAddress -> WorkdayData.location
        mapping.put("temporaryAddress", "city"); // PsSubmission.temporaryAddress -> WorkdayData.city
        
        return mapping;
    }

    /**
     * Lấy danh sách các field chung giữa 3 entity
     */
    public static Map<String, String[]> getCommonFields() {
        Map<String, String[]> commonFields = new HashMap<>();
        
        // Thông tin cá nhân cơ bản
        commonFields.put("fullName", new String[]{"fullName", "fullName", "employeeFullNameEn"});
        commonFields.put("gender", new String[]{"gender", "gender", "gender"});
        commonFields.put("maritalStatus", new String[]{"maritalStatus", "maritalStatus", "maritalStatus"});
        
        // Thông tin địa chỉ
        commonFields.put("permanentAddress", new String[]{"permanentAddress", "location", "permanentAddress"});
        
        // Thông tin công việc
        commonFields.put("project", new String[]{"project", "process", "project"});
        
        // Thông tin tài chính
        commonFields.put("bankName", new String[]{"bankName", "bankName", "bankName"});
        
        return commonFields;
    }

    /**
     * Lấy danh sách các field chỉ có trong LineupData
     */
    public static String[] getLineupDataOnlyFields() {
        return new String[]{
            "nationalId", "phone", "dob", "educationLevel", "workExperience",
            "recruitmentSource", "attachedCv", "referrerEmployeeNameCode",
            "identityCardIssueDate", "temporaryResidenceAddress", "identityCardIssuePlace",
            "oldIdentityCardNumber", "placeOfBirth", "ethnicity", "socialInsuranceNumber",
            "taxIdentificationNumber", "preferredHealthInsuranceHospital",
            "bankAccountNumber", "bankBranchName", "householdHeadName",
            "householdHeadGender", "householdHeadDob", "householdHeadBirthCertificateIssuePlace",
            "householdHeadIdentityCardNumber", "relationshipToHouseholdHead",
            "emergencyContactPhone", "identityCardFrontImage", "identityCardBackImage",
            "identityQrImage", "diplomaImage", "graduatedSchoolName", "educationPeriod",
            "japaneseKoreanProficiency", "submittedAt", "graduatedSchoolNameRequired",
            "japaneseKoreanCertificate"
        };
    }

    /**
     * Lấy danh sách các field chỉ có trong WorkdayData
     */
    public static String[] getWorkdayDataOnlyFields() {
        return new String[]{
            "employeeId", "previousPayrollId", "firstName", "middleName", "lastName",
            "workRelatedStatus", "workRelatedExtendedStatus", "serviceType", "wahHybridPlatform",
            "originalDateOfHire", "legalEmployerHireDate", "continuousServiceDate",
            "fixedTermHireEndDate", "contractEndDate", "personType", "workerCategory",
            "timeType", "employeeType", "lastPromotionDate", "assignmentCategory",
            "emailWork", "businessUnit", "jobCode", "jobTitle", "businessTitle",
            "costCenterId", "costCenterName", "locationCode", "locationName",
            "cnxBu", "concentrixLob", "process", "company", "managementLevel",
            "jobLevel", "compensationGrade", "jobFunctionDescription", "jobFamily",
            "msa", "msaClient", "msaProgram", "activityId", "supervisorId",
            "supervisorFullName", "supervisorEmailId", "manager02Id", "manager02FullName",
            "manager02EmailId", "compCode", "city", "location", "country",
            "employeeStatus", "workShift", "productionLanguage"
        };
    }

    /**
     * Lấy danh sách các field chỉ có trong PsSubmission
     */
    public static String[] getPsSubmissionOnlyFields() {
        return new String[]{
            "id", "pic", "entities", "employeeId", "employeeFullNameEn",
            "employeeFullNameVn", "dateOfJoining", "project", "lwdOnWorkday",
            "lwdActual", "businessTitleEn", "businessTitleVn", "dateOfBirth",
            "ethnicity", "birthPlace", "nationality", "idCard", "issuedDate",
            "issuedPlace", "oldIdCardNumber", "temporaryAddress", "education",
            "mobilePhoneNumber", "cnxEmail", "personalEmail", "emergencyContact",
            "careerLevel", "personalTaxCode", "dependentPerson", "socialInsuranceNumber",
            "hospitalName", "bankAccount", "supervisor", "remark"
        };
    }
}
