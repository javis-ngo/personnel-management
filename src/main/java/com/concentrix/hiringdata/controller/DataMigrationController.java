package com.concentrix.hiringdata.controller;

import com.concentrix.hiringdata.service.IHrSubmissionService;
import com.concentrix.hiringdata.service.ILineupDataService;
import com.concentrix.hiringdata.service.IWorkdayDataService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/v1")
@Slf4j
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class DataMigrationController {

    ILineupDataService lineupDataService;
    IWorkdayDataService workdayDataService;
    IHrSubmissionService hrSubmissionService;

    @PostMapping("/lineup/import")
    public ResponseEntity<String> importLineupExcel(@RequestParam("file") MultipartFile file) {
        lineupDataService.importExcel(file);
        return ResponseEntity.ok("File imported successfully");
    }

    @PostMapping("/workday/import")
    public ResponseEntity<String> importWorkdayExcel(@RequestParam("file") MultipartFile file) {
        workdayDataService.importExcel(file);
        return ResponseEntity.ok("File imported successfully");
    }

    @PostMapping("/hr-submission/import")
    public ResponseEntity<String> importHrSubmissionExcel(@RequestParam("file") MultipartFile file) {
        hrSubmissionService.importExcel(file);
        return ResponseEntity.ok("File imported successfully");
    }
}
