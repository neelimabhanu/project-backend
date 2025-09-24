package com.learninghub.controller;

import com.learninghub.model.Quiz;
import com.learninghub.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

@RestController
@RequestMapping("/api/quizzes")
@CrossOrigin(origins = "http://localhost:5173")
public class QuizController {
    
    @Autowired
    private QuizService quizService;
    
    @GetMapping("/{id}")
    public Quiz getQuizById(@PathVariable Long id) {
        return quizService.getQuizById(id).orElse(null);
    }
    
    @PostMapping
    public Quiz createQuiz(@RequestBody Quiz quiz) {
        return quizService.createQuiz(quiz);
    }
    
    @PutMapping("/{id}")
    public Quiz updateQuiz(@PathVariable Long id, @RequestBody Quiz quizDetails) {
        return quizService.updateQuiz(id, quizDetails);
    }
    
    @DeleteMapping("/{id}")
    public String deleteQuiz(@PathVariable Long id) {
        boolean deleted = quizService.deleteQuiz(id);
        return deleted ? "Quiz deleted successfully" : "Quiz not found";
    }
}