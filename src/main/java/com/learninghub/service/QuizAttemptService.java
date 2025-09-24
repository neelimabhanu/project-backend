
package com.learninghub.service;

import com.learninghub.model.Quiz;
import com.learninghub.model.QuizAttempt;
import com.learninghub.model.User;
import com.learninghub.repository.QuizAttemptRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class QuizAttemptService {
    @Autowired
    private QuizAttemptRepository quizAttemptRepository;
    
    public List<QuizAttempt> getAllQuizAttempts() {
        return quizAttemptRepository.findAll();
    }
    
    public List<QuizAttempt> getQuizAttemptsByStudent(User student) {
        return quizAttemptRepository.findByStudent(student);
    }
    
    public List<QuizAttempt> getQuizAttemptsByQuiz(Quiz quiz) {
        return quizAttemptRepository.findByQuiz(quiz);
    }
    
    public List<QuizAttempt> getQuizAttemptsByStudentAndQuiz(User student, Quiz quiz) {
        return quizAttemptRepository.findByStudentAndQuiz(student, quiz);
    }
    
    public QuizAttempt createQuizAttempt(QuizAttempt quizAttempt) {
        return quizAttemptRepository.save(quizAttempt);
    }
    
    public boolean deleteQuizAttempt(Long id) {
        if (quizAttemptRepository.existsById(id)) {
            quizAttemptRepository.deleteById(id);
            return true;
        }
        return false;
    }
}