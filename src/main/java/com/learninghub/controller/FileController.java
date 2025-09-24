package com.learninghub.controller;

import com.learninghub.model.Announcement;
import com.learninghub.model.FileEntity;
import com.learninghub.model.User;
import com.learninghub.service.AnnouncementService;
import com.learninghub.service.FileService;
import com.learninghub.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/files")
@CrossOrigin(origins = "http://localhost:5173")
public class FileController {
    
    @Autowired
    private FileService fileService;
    
    @Autowired
    private AnnouncementService announcementService;
    
    @Autowired
    private UserService userService;
    
    @PostMapping("/upload")
    public ResponseEntity<?> uploadFile(@RequestParam("file") MultipartFile file, 
                                      @RequestParam("userId") Long userId) {
        try {
            User user = userService.getUserById(userId).orElse(null);
            if (user == null) {
                return ResponseEntity.badRequest().body("User not found");
            }
            
            FileEntity savedFile = fileService.saveFile(file, user);
            return ResponseEntity.ok(savedFile);
            
        } catch (IOException e) {
            return ResponseEntity.badRequest().body("File upload failed: " + e.getMessage());
        }
    }
    
    @GetMapping("/all")
    public List<FileEntity> getAllFiles() {
        return fileService.getAllFiles();
    }
    
    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getFilesForUser(@PathVariable Long userId) {
        try {
            List<FileEntity> files = fileService.getFilesByUserId(userId);
            return ResponseEntity.ok(files);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error fetching files: " + e.getMessage());
        }
    }
    
    @GetMapping("/download/{fileId}")
    public ResponseEntity<Resource> downloadFile(@PathVariable Long fileId) {
        try {
            return fileService.downloadFile(fileId);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
    @GetMapping("/test")
    public ResponseEntity<String> testEndpoint() {
        return ResponseEntity.ok("File controller is working!");
    }
    @PostMapping("/announcement")
    public ResponseEntity<?> createAnnouncement(@RequestBody AnnouncementRequest request,
                                              @RequestParam("userId") Long userId) {
        try {
            User user = userService.getUserById(userId).orElse(null);
            if (user == null) {
                return ResponseEntity.badRequest().body("User not found");
            }
            
            Announcement announcement = announcementService.createAnnouncement(
                request.getTitle(), 
                request.getMessage(), 
                user
            );
            
            return ResponseEntity.ok(announcement);
            
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Announcement creation failed: " + e.getMessage());
        }
    }
    
    @GetMapping("/announcements")
    public List<Announcement> getAllAnnouncements() {
        return announcementService.getAllAnnouncements();
    }
    
    @GetMapping("/announcements/user/{userId}")
    public ResponseEntity<?> getAnnouncementsForUser(@PathVariable Long userId) {
        try {
            List<Announcement> announcements = announcementService.getAnnouncementsByUserId(userId);
            return ResponseEntity.ok(announcements);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error fetching announcements: " + e.getMessage());
        }
    }

    public static class AnnouncementRequest {
        private String title;
        private String message;
        
        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }
        
        public String getMessage() { return message; }
        public void setMessage(String message) { this.message = message; }
    }
}