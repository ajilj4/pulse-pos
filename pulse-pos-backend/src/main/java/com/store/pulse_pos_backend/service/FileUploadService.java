package com.store.pulse_pos_backend.service;

import org.springframework.web.multipart.MultipartFile;

public interface FileUploadService {

    String fileS3Upload(String path, MultipartFile file);
    Boolean deleteS3File(String file);
}
