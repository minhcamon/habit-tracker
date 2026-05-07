package com.habitbet.api.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class CloudinaryService {

    // Giả lập luồng upload file lên Cloudinary (Phase 1)
    public String uploadImage(MultipartFile file) {
        return "https://res.cloudinary.com/demo/image/upload/sample_habit_proof.jpg";
    }
}
