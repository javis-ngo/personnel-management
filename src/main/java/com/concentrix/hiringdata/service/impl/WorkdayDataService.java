package com.concentrix.hiringdata.service.impl;

import com.concentrix.hiringdata.entity.WorkdayData;
import com.concentrix.hiringdata.exception.CustomException;
import com.concentrix.hiringdata.exception.ErrorCode;
import com.concentrix.hiringdata.repository.WorkdayDataRepository;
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
@Slf4j
public class WorkdayDataService implements com.concentrix.hiringdata.service.IWorkdayDataService {
    WorkdayDataRepository workdayDataRepository;
    static int BATCH_SIZE = 1000;
    static int TEMP = 1000;
    static int WORKDAY_DATA_HEADER_ROW = 11;
    @Override
    public void importExcel(MultipartFile file) {
        if(file.isEmpty()) {
            throw new CustomException(FILE_NOT_FOUND);
        }
        try (Workbook workbook = WorkbookFactory.create(file.getInputStream())) {
            Sheet sheet = workbook.getSheetAt(0); // Lấy sheet đầu tiên
            List<WorkdayData> workdayDataList = new ArrayList<>();

            for (Row row : sheet) {
                if (row.getRowNum() <= WORKDAY_DATA_HEADER_ROW) continue; // Bỏ qua header row
                WorkdayData data = WorkdayData.builder()
                        .employeeId(getStringCellValue(row, 0))
                        .previousPayrollId(getStringCellValue(row, 1))
                        .firstName(getStringCellValue(row, 2))
                        .middleName(getStringCellValue(row, 3))
                        .lastName(getStringCellValue(row, 4))
                        .fullName(getStringCellValue(row, 5))
                        .workRelatedStatus(getStringCellValue(row, 6))
                        .workRelatedExtendedStatus(getStringCellValue(row, 7))
                        .serviceType(getStringCellValue(row, 8))
                        .wahHybridPlatform(getStringCellValue(row, 9))
                        .originalDateOfHire(getLocalDateCellValue(row, 10))
                        .legalEmployerHireDate(getLocalDateCellValue(row, 11))
                        .continuousServiceDate(getLocalDateCellValue(row, 12))
                        .fixedTermHireEndDate(getLocalDateCellValue(row, 13))
                        .contractEndDate(getLocalDateCellValue(row, 14))
                        .personType(getStringCellValue(row, 15))
                        .workerCategory(getStringCellValue(row, 16))
                        .timeType(getStringCellValue(row, 17))
                        .employeeType(getStringCellValue(row, 18))
                        .lastPromotionDate(getLocalDateCellValue(row, 19))
                        .assignmentCategory(getStringCellValue(row, 20))
                        .emailWork(getStringCellValue(row, 21))
                        .businessUnit(getStringCellValue(row, 22))
                        .jobCode(getStringCellValue(row, 23))
                        .jobTitle(getStringCellValue(row, 24))
                        .businessTitle(getStringCellValue(row, 25))
                        .costCenterId(getStringCellValue(row, 26))
                        .costCenterName(getStringCellValue(row, 27))
                        .locationCode(getStringCellValue(row, 28))
                        .locationName(getStringCellValue(row, 29))
                        .cnxBu(getStringCellValue(row, 30))
                        .concentrixLob(getStringCellValue(row, 31))
                        .process(getStringCellValue(row, 32))
                        .company(getStringCellValue(row, 33))
                        .managementLevel(getStringCellValue(row, 34))
                        .jobLevel(getStringCellValue(row, 35))
                        .compensationGrade(getStringCellValue(row, 36))
                        .jobFunctionDescription(getStringCellValue(row, 37))
                        .jobFamily(getStringCellValue(row, 38))
                        .msa(getStringCellValue(row, 39))
                        .msaClient(getStringCellValue(row, 40))
                        .msaProgram(getStringCellValue(row, 41))
                        .activityId(getStringCellValue(row, 42))
                        .supervisorId(getStringCellValue(row, 43))
                        .supervisorFullName(getStringCellValue(row, 44))
                        .supervisorEmailId(getStringCellValue(row, 45))
                        .manager02Id(getStringCellValue(row, 46))
                        .manager02FullName(getStringCellValue(row, 47))
                        .manager02EmailId(getStringCellValue(row, 48))
                        .compCode(getStringCellValue(row, 49))
                        .city(getStringCellValue(row, 50))
                        .location(getStringCellValue(row, 51))
                        .country(getStringCellValue(row, 52))
                        .employeeStatus(getStringCellValue(row, 53))
                        .workShift(getStringCellValue(row, 54))
                        .productionLanguage(getStringCellValue(row, 55))
                        .build();

                if (data.getEmployeeId() == null) {
                    log.info("Employee Id is null");
                    workdayDataRepository.saveAll(workdayDataList);
                    workdayDataList.clear();
                    break;
                }
                workdayDataList.add(data);
                if (workdayDataList.size() == BATCH_SIZE) {
                    workdayDataRepository.saveAll(workdayDataList);
                    workdayDataList.clear();
                    log.info("[REPOSITORY] Save data in temp {}", TEMP);
                    TEMP++;
                }
            }

            // Save remaining records that didn't fill a full batch
            if (!workdayDataList.isEmpty()) {
                workdayDataRepository.saveAll(workdayDataList);
                workdayDataList.clear();
                log.info("[REPOSITORY] Save final partial batch, temp {}", TEMP);
                TEMP++;
            }

        } catch (Exception e) {
            log.error(e.getMessage(), e);
            throw new CustomException(ErrorCode.EXCEL_IMPORT_FAILED, file.getName());
        }
    }
}
