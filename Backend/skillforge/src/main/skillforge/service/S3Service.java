package com.example.skillforge.Services;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class S3Service {

    public String uploadFile(MultipartFile file) {
        // AWS S3 upload logic
        return "https://s3.amazonaws.com/skillforge/" + file.getOriginalFilename();
    }
}
