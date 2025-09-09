package com.example.S3DemoApplication.controller;

import com.example.S3DemoApplication.service.S3Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
public class S3Controller {
    @Autowired
    private S3Service s3Service;

    @PostMapping("/upload") //upload a file
    public ResponseEntity<String> upload(@RequestParam("file") MultipartFile file) throws IOException, IOException {
        s3Service.uploadFile(file);
        return ResponseEntity.ok("File uploaded successfully!");
    }

    @GetMapping("/download/{filename}") //download a file
    public ResponseEntity<byte[]> download(@PathVariable String filename) {
        byte[] data = s3Service.downloadFile(filename);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + filename)
                .body(data);
    }

    @DeleteMapping("/delete/{fileName}") //delete a file
    public ResponseEntity<String> deleteFile(@PathVariable String fileName) {
        String response = s3Service.deleteFile(fileName);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/files") //view all existing files
    public ResponseEntity<List<String>> listFiles() {
        return ResponseEntity.ok(s3Service.listFiles());
    }

    @GetMapping("/presign/{fileName}") //download link
    public ResponseEntity<String> getPresignedUrl(@PathVariable String fileName) {
        return ResponseEntity.ok(s3Service.generatePresignedUrl(fileName));
    }

    @GetMapping("/exists/{fileName}")//check if file exists
    public ResponseEntity<Boolean> checkFile(@PathVariable String fileName) {
        return ResponseEntity.ok(s3Service.doesFileExist(fileName));
    }
}
