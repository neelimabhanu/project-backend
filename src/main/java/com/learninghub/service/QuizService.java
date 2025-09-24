package com.learninghub.service;

import com.learninghub.model.Module;
import com.learninghub.model.Quiz;
import com.learninghub.repository.QuizRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class QuizService {
    @Autowired
    private QuizRepository quizRepository;
    
    public Optional<Quiz> getQuizById(Long id) {
        return quizRepository.findById(id);
    }
    
    public Optional<Quiz> getQuizByModule(Module module) {
        return quizRepository.findByModule(module);
    }
    
    public Optional<Quiz> getQuizByModuleId(Long moduleId) { // Add this method
        return quizRepository.findByModuleId(moduleId);
    }
    
    public Quiz createQuiz(Quiz quiz) {
        return quizRepository.save(quiz);
    }
    
    public Quiz updateQuiz(Long id, Quiz quizDetails) {
        Optional<Quiz> quizOptional = quizRepository.findById(id);
        if (quizOptional.isPresent()) {
            Quiz quiz = quizOptional.get();
            quiz.setTitle(quizDetails.getTitle());
            quiz.setQuestions(quizDetails.getQuestions());
            return quizRepository.save(quiz);
        }
        return null;
    }
    
    public boolean deleteQuiz(Long id) {
        if (quizRepository.existsById(id)) {
            quizRepository.deleteById(id);
            return true;
        }
        return false;
    }
}