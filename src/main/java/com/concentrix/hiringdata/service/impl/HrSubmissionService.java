package com.concentrix.hiringdata.service.impl;

import com.concentrix.hiringdata.dto.request.HrSubmissionRequest;
import com.concentrix.hiringdata.dto.response.HrSubmissionResponse;
import com.concentrix.hiringdata.entity.HrSubmission;
import com.concentrix.hiringdata.entity.LineupData;
import com.concentrix.hiringdata.entity.WorkdayData;
import com.concentrix.hiringdata.exception.CustomException;
import com.concentrix.hiringdata.exception.ErrorCode;
import com.concentrix.hiringdata.repository.HrSubmissionRepository;
import com.concentrix.hiringdata.repository.LineupDataRepository;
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
import java.util.Optional;

import static com.concentrix.hiringdata.utils.ExcelUtil.*;
import com.concentrix.hiringdata.service.IHrSubmissionService;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Slf4j
public class HrSubmissionService implements IHrSubmissionService {
    LineupDataRepository  lineupDataRepository;
    WorkdayDataRepository workdayDataRepository;
    HrSubmissionRepository hrSubmissionRepository;
    
    static int BATCH_SIZE = 1000;
    static int TEMP = 1;
    static int HR_SUBMISSION_HEADER_ROW = 1;

    @Override
    public List<HrSubmissionResponse> createHrSubmission(List<HrSubmissionRequest> requests) {
        List<String> dataNotFound = new ArrayList<>();
        List<HrSubmission>  hrSubmissions = new ArrayList<>();
        for (HrSubmissionRequest hrSubmissionRequest : requests) {
            Optional<LineupData> lineupDataOptional = lineupDataRepository.findById(hrSubmissionRequest.getEmployeeId());
            Optional<WorkdayData> workdayDataOptional = workdayDataRepository.findById(hrSubmissionRequest.getNationalId());
            if(lineupDataOptional.isEmpty() || workdayDataOptional.isEmpty()) {
                String missingData = String.format("employeeId: %s, nationalId: %s", hrSubmissionRequest.getEmployeeId(),
                        hrSubmissionRequest.getNationalId());
                dataNotFound.add(missingData);
            } else {
                HrSubmission hrSubmission = HrSubmission.toHrSubmission(hrSubmissionRequest);
                hrSubmission.setLineup(lineupDataOptional.get());
                hrSubmission.setWorkday(workdayDataOptional.get());
                hrSubmissions.add(hrSubmission);
            }
        }

        if(!dataNotFound.isEmpty()) {
            throw new CustomException(ErrorCode.HR_SUBMISSION_MISSING_RELATED_DATA, String.join(", ", dataNotFound));
        }

        hrSubmissionRepository.saveAll(hrSubmissions);
        return hrSubmissions.stream().map(HrSubmissionResponse::toHrSubmissionResponse).toList();
    }

    @Override
    public void importExcel(MultipartFile file) {
        if(file.isEmpty()) {
            throw new CustomException(ErrorCode.FILE_NOT_FOUND);
        }
        try (Workbook workbook = WorkbookFactory.create(file.getInputStream())) {
            Sheet sheet = workbook.getSheetAt(0); // Lấy sheet đầu tiên
            List<HrSubmission> hrSubmissionList = new ArrayList<>();
            List<String> dataNotFound = new ArrayList<>();
            
            for (Row row : sheet) {
                if (row.getRowNum() <= HR_SUBMISSION_HEADER_ROW) continue; // Bỏ qua header row
                if (isRowEmpty(row, 30)) continue; // Bỏ qua dòng trống (căn theo cột cuối)

                String employeeId = getStringCellValue(row, 5);
                String nationalId = getStringCellValue(row, 36);

                // Skip if both key fields are empty
                if (employeeId == null && nationalId == null) continue;

                // Find related entities by primary keys
                Optional<WorkdayData> workdayDataOptional = Optional.empty();
                Optional<LineupData> lineupDataOptional = Optional.empty();

                if (employeeId != null) {
                    workdayDataOptional = workdayDataRepository.findById(employeeId);
                }
                if (nationalId != null) {
                    lineupDataOptional = lineupDataRepository.findById(nationalId);
                }

                if (workdayDataOptional.isEmpty() || lineupDataOptional.isEmpty()) {
                    String missingData = String.format("employeeId: %s, nationalId: %s", employeeId, nationalId);
                    dataNotFound.add(missingData);
                    log.warn("Data not found for {}", missingData);
                    continue;
                }

//                if(!dataNotFound.isEmpty()) {
//                    throw new CustomException(ErrorCode.HR_SUBMISSION_MISSING_RELATED_DATA, String.join("\n", dataNotFound));
//                }

                HrSubmission data = HrSubmission.builder()
                        .workdayId(getStringCellValue(row, 4))
                        .hireDate(getLocalDateCellValue(row, 7))
                        .gender(getStringCellValue(row, 8))
                        .dob(getLocalDateCellValue(row, 9))
                        .maritalStatus(getStringCellValue(row, 10))
                        .phoneType(getStringCellValue(row, 15))
                        .phoneNumber(getStringCellValue(row, 16))
                        .emailType(getStringCellValue(row, 22))
                        .homeEmailAddress(getStringCellValue(row, 23))
                        .reason(getStringCellValue(row, 24))
                        .employeeType(getStringCellValue(row, 25))
                        .jobProfile(getStringCellValue(row, 26))
                        .timeType(getStringCellValue(row, 27))
                        .location(getStringCellValue(row, 28))
                        .payRateType(getStringCellValue(row, 29))
                        .legalEntity(getStringCellValue(row, 30))
                        .careerLevel(getStringCellValue(row, 34))
                        .legislationCode(getStringCellValue(row, 35))
                        .startDate(getLocalDateCellValue(row, 44))
                        .endDate(getLocalDateCellValue(row, 45))
                        .basePay(getDoubleCellValue(row, 46))
                        .positionAllowance(getDoubleCellValue(row, 47))
                        .mealAllowanceMonthly(getDoubleCellValue(row, 48))
                        .languageAllowance(getDoubleCellValue(row, 49))
                        .complexityAllowance(getDoubleCellValue(row, 50))
                        .kpiIncentive(getDoubleCellValue(row, 51))
                        .recruiterName(getStringCellValue(row, 63))
                        .requisitionNo(getStringCellValue(row, 65))
                        .workday(workdayDataOptional.get())
                        .lineup(lineupDataOptional.get())
                        .build();

                hrSubmissionList.add(data);
                if (hrSubmissionList.size() == BATCH_SIZE) {
                    hrSubmissionRepository.saveAll(hrSubmissionList);
                    hrSubmissionList.clear();
                    log.info("[REPOSITORY] Save data in temp {}", TEMP);
                    TEMP++;
                }
            }

            // Save remaining records that didn't fill a full batch
            if (!hrSubmissionList.isEmpty()) {
                hrSubmissionRepository.saveAll(hrSubmissionList);
                hrSubmissionList.clear();
                log.info("[REPOSITORY] Save final partial batch, temp {}", TEMP);
                TEMP++;
            }

        } catch (Exception e) {
            log.error(e.getMessage(), e);
            throw new CustomException(ErrorCode.EXCEL_IMPORT_FAILED, file.getName());
        }
    }

}
