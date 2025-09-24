package com.learninghub.service;

import com.learninghub.model.Announcement;
import com.learninghub.model.User;
import com.learninghub.repository.AnnouncementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AnnouncementService {
    
    @Autowired
    private AnnouncementRepository announcementRepository;
    
    @Autowired
    private UserService userService;
    
    public Announcement createAnnouncement(String title, String message, User createdBy) {
        Announcement announcement = new Announcement();
        announcement.setTitle(title);
        announcement.setMessage(message);
        announcement.setCreatedBy(createdBy);
        
        return announcementRepository.save(announcement);
    }
    
    public List<Announcement> getAllAnnouncements() {
        return announcementRepository.findAllByOrderByCreatedAtDesc();
    }
    
    public List<Announcement> getAnnouncementsByUserId(Long userId) {
        // For now, return all announcements. You can implement user-specific filtering later
        return announcementRepository.findAllByOrderByCreatedAtDesc();
    }
}