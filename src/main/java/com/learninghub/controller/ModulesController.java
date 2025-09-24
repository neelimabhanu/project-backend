package com.learninghub.controller;

import com.learninghub.model.Module;
import com.learninghub.service.ModuleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/modules")
@CrossOrigin(origins = "http://localhost:5173")
public class ModulesController {
    
    @Autowired
    private ModuleService moduleService;
    
    @GetMapping("/course/{courseId}")
    public List<Module> getModulesByCourse(@PathVariable Long courseId) {
        return moduleService.getModulesByCourseId(courseId);
    }
    
    @GetMapping("/{id}") // Add this endpoint
    public Module getModuleById(@PathVariable Long id) {
        return moduleService.getModuleById(id).orElse(null);
    }
}