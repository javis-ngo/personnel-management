package com.concentrix.hiringdata.service;

import org.springframework.web.multipart.MultipartFile;

public interface ILineupDataService {
    void importExcel(MultipartFile file);
}
