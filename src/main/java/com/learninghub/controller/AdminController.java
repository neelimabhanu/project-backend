package com.learninghub.controller;

import com.learninghub.model.User;
import com.learninghub.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "http://localhost:5173")
public class AdminController {
    
    @Autowired
    private UserService userService;
    
    // Get all users
    @GetMapping("/users")
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }
    
    // Upload file (photos, videos, documents)
    @PostMapping("/upload")
    public ResponseEntity<String> uploadFile(@RequestParam("file") MultipartFile file) {
        try {
            // Save file logic here (to disk or cloud storage)
            String fileName = file.getOriginalFilename();
            String fileUrl = "/uploads/" + fileName; // Or cloud storage URL
            
            // TODO: Save file metadata to database
            return ResponseEntity.ok("File uploaded successfully: " + fileUrl);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("File upload failed: " + e.getMessage());
        }
    }
    
    // Get user statistics
    @GetMapping("/stats")
    public ResponseEntity<?> getDashboardStats() {
        // TODO: Implement statistics logic
        return ResponseEntity.ok("Dashboard statistics");
    }
}