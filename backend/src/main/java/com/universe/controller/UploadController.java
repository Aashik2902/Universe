package com.universe.controller;

import com.universe.service.UploadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/upload")
@CrossOrigin
public class UploadController {

    @Autowired private UploadService uploadService;

    @PostMapping("/qr")
    public String uploadQr(@RequestParam("file") MultipartFile file) {
        return uploadService.uploadQr(file);
    }
}
