package com.concentrix.hiringdata.service;

import org.springframework.web.multipart.MultipartFile;

public interface IWorkdayDataService {
    void importExcel(MultipartFile file);
}
