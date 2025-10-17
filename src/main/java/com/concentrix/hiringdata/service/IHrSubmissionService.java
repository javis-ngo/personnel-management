package com.concentrix.hiringdata.service;

import com.concentrix.hiringdata.dto.request.HrSubmissionRequest;
import com.concentrix.hiringdata.dto.response.HrSubmissionResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface IHrSubmissionService {
    List<HrSubmissionResponse> createHrSubmission(List<HrSubmissionRequest> requests);

    void importExcel(MultipartFile file);
}
