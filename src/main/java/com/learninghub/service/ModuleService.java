package com.learninghub.service;

import com.learninghub.model.Module;
import com.learninghub.repository.ModuleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ModuleService {
    
    @Autowired
    private ModuleRepository moduleRepository;
    
    @Autowired
    private QuizService quizService; // Add this
    
    public List<Module> getModulesByCourseId(Long courseId) {
        List<Module> modules = moduleRepository.findByCourseId(courseId);
        
        // Load quizzes for each module
        for (Module module : modules) {
            if (module.getQuiz() == null) {
                quizService.getQuizByModule(module).ifPresent(module::setQuiz);
            }
        }
        
        return modules;
    }
    
    public Optional<Module> getModuleById(Long id) {
        Optional<Module> module = moduleRepository.findById(id);
        module.ifPresent(mod -> {
            if (mod.getQuiz() == null) {
                quizService.getQuizByModule(mod).ifPresent(mod::setQuiz);
            }
        });
        return module;
    }
}