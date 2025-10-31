package com.universe.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.nio.file.*;

@Service
public class UploadService {
    public String uploadQr(MultipartFile file) {
        try {
            Path folder = Paths.get("uploads/");
            if (!Files.exists(folder)) Files.createDirectories(folder);
            Path filePath = folder.resolve(file.getOriginalFilename());
            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
            return "Uploaded Successfully: " + filePath;
        } catch (Exception e) {
            return "Error uploading: " + e.getMessage();
        }
    }
}
