package com.learninghub.service;

import com.learninghub.model.FileEntity;
import com.learninghub.model.User;
import com.learninghub.repository.FileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

@Service
public class FileService {
    
    @Autowired
    private FileRepository fileRepository;
    
    private static final String UPLOAD_DIR = "uploads/";
    
    public FileEntity saveFile(MultipartFile file, User uploadedBy) throws IOException {
        // Create upload directory if it doesn't exist
        Path uploadPath = Paths.get(UPLOAD_DIR);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }
        
        // Generate unique filename
        String uniqueFileName = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
        Path filePath = uploadPath.resolve(uniqueFileName);
        
        // Save file to disk
        Files.copy(file.getInputStream(), filePath);
        
        // Save file metadata to database
        FileEntity fileEntity = new FileEntity();
        fileEntity.setFilename(uniqueFileName);
        fileEntity.setOriginalName(file.getOriginalFilename());
        fileEntity.setFilePath(filePath.toString());
        fileEntity.setFileSize(file.getSize());
        fileEntity.setFileType(file.getContentType());
        fileEntity.setUploadedBy(uploadedBy);
        
        return fileRepository.save(fileEntity);
    }
    
    public List<FileEntity> getAllFiles() {
        return fileRepository.findAllByOrderByUploadedAtDesc();
    }
    
    public List<FileEntity> getFilesByUserId(Long userId) {
        // For now, return all files. You can implement user-specific filtering later
        return fileRepository.findAllByOrderByUploadedAtDesc();
    }
    
    public ResponseEntity<Resource> downloadFile(Long fileId) {
        try {
            FileEntity fileEntity = fileRepository.findById(fileId)
                .orElseThrow(() -> new RuntimeException("File not found"));
            
            Path filePath = Paths.get(fileEntity.getFilePath());
            Resource resource = new org.springframework.core.io.UrlResource(filePath.toUri());
            
            if (resource.exists() && resource.isReadable()) {
                return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, 
                           "attachment; filename=\"" + fileEntity.getOriginalName() + "\"")
                    .body(resource);
            } else {
                throw new RuntimeException("File not found or not readable");
            }
        } catch (Exception e) {
            throw new RuntimeException("Error downloading file: " + e.getMessage());
        }
    }
}