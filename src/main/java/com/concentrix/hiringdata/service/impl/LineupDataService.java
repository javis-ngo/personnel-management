package com.concentrix.hiringdata.service.impl;

import com.concentrix.hiringdata.entity.LineupData;
import com.concentrix.hiringdata.exception.CustomException;
import com.concentrix.hiringdata.exception.ErrorCode;
import com.concentrix.hiringdata.repository.LineupDataRepository;
import jakarta.transaction.Transactional;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.*;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

import static com.concentrix.hiringdata.exception.ErrorCode.FILE_NOT_FOUND;
import static com.concentrix.hiringdata.utils.ExcelUtil.getLocalDateCellValue;
import static com.concentrix.hiringdata.utils.ExcelUtil.getStringCellValue;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Transactional
@Slf4j
public class LineupDataService implements com.concentrix.hiringdata.service.ILineupDataService {
    LineupDataRepository lineupDataRepository;
    static int BATCH_SIZE = 1000;
    static int TEMP = 1;
    static int LINEUP_DATA_HEADER_ROW = 11;

    @Override
    public void importExcel(MultipartFile file) {
        if(file.isEmpty()) {
            throw new CustomException(FILE_NOT_FOUND);
        }
        try (Workbook workbook = WorkbookFactory.create(file.getInputStream())) {
            Sheet sheet = workbook.getSheetAt(0); // Lấy sheet đầu tiên
            List<LineupData> lineupDataList = new ArrayList<>();

            for (Row row : sheet) {
                if (row.getRowNum() == LINEUP_DATA_HEADER_ROW) continue; // Bỏ qua header row

                LineupData data = LineupData.builder()
                        .nationalId(getStringCellValue(row, 0))
                        .fullName(getStringCellValue(row, 1))
                        .phone(getStringCellValue(row, 2))
                        .email(getStringCellValue(row, 3))
                        .gender(getStringCellValue(row, 4))
                        .maritalStatus(getStringCellValue(row, 5))
                        .dob(getLocalDateCellValue(row, 6))
                        .permanentAddress(getStringCellValue(row, 7))
                        .educationLevel(getStringCellValue(row, 8))
                        .workExperience(getStringCellValue(row, 9))
                        .recruitmentSource(getStringCellValue(row, 10))
                        .attachedCv(getStringCellValue(row, 11))
                        .referrerEmployeeNameCode(getStringCellValue(row, 12))
                        .project(getStringCellValue(row, 13))
                        .position(getStringCellValue(row, 14))
                        .identityCardIssueDate(getLocalDateCellValue(row, 15))
                        .temporaryResidenceAddress(getStringCellValue(row, 16))
                        .identityCardIssuePlace(getStringCellValue(row, 17))
                        .oldIdentityCardNumber(getStringCellValue(row, 18))
                        .placeOfBirth(getStringCellValue(row, 19))
                        .ethnicity(getStringCellValue(row, 20))
                        .socialInsuranceNumber(getStringCellValue(row, 21))
                        .taxIdentificationNumber(getStringCellValue(row, 22))
                        .preferredHealthInsuranceHospital(getStringCellValue(row, 23))
                        .bankAccountNumber(getStringCellValue(row, 24))
                        .bankName(getStringCellValue(row, 25))
                        .bankBranchName(getStringCellValue(row, 26))
                        .householdHeadName(getStringCellValue(row, 27))
                        .householdHeadGender(getStringCellValue(row, 28))
                        .householdHeadDob(getLocalDateCellValue(row, 29))
                        .householdHeadBirthCertificateIssuePlace(getStringCellValue(row, 30))
                        .householdHeadIdentityCardNumber(getStringCellValue(row, 31))
                        .relationshipToHouseholdHead(getStringCellValue(row, 32))
                        .emergencyContactPhone(getStringCellValue(row, 33))
                        .identityCardFrontImage(getStringCellValue(row, 34))
                        .identityCardBackImage(getStringCellValue(row, 35))
                        .identityQrImage(getStringCellValue(row, 36))
                        .diplomaImage(getStringCellValue(row, 37))
                        .graduatedSchoolName(getStringCellValue(row, 38))
                        .educationPeriod(getStringCellValue(row, 39))
                        .japaneseKoreanProficiency(getStringCellValue(row, 40))
                        .submittedAt(getLocalDateCellValue(row, 41))
                        .graduatedSchoolNameRequired(getStringCellValue(row, 42))
                        .japaneseKoreanCertificate(getStringCellValue(row, 43))
                        .build();

                lineupDataList.add(data);
                if (lineupDataList.size() == BATCH_SIZE) {
                    lineupDataRepository.saveAll(lineupDataList);
                    lineupDataList.clear();
                    log.info("[REPOSITORY] Save data in temp {}", TEMP);
                    TEMP++;
                }
            }

            // Save remaining records that didn't fill a full batch
            if (!lineupDataList.isEmpty()) {
                lineupDataRepository.saveAll(lineupDataList);
                lineupDataList.clear();
                log.info("[REPOSITORY] Save final partial batch, temp {}", TEMP);
                TEMP++;
            }

        } catch (Exception e) {
            log.error(e.getMessage(), e);
            throw new CustomException(ErrorCode.EXCEL_IMPORT_FAILED, file.getName());
        }
    }
}
