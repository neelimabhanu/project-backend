package com.learninghub.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "quiz_attempts")
public class QuizAttempt {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "student_id", nullable = false)
    private User student;
    
    @ManyToOne
    @JoinColumn(name = "quiz_id", nullable = false)
    private Quiz quiz;
    
    @Column(nullable = false)
    private Integer score;
    
    @Column(name = "max_score", nullable = false)
    private Integer maxScore;
    
    @Column(columnDefinition = "TEXT", nullable = false)
    private String answers; // JSON string
    
    @Column(name = "attempted_at")
    private LocalDateTime attemptedAt;
    
    // Constructors
    public QuizAttempt() {
        this.attemptedAt = LocalDateTime.now();
    }
    
    public QuizAttempt(User student, Quiz quiz, Integer score, Integer maxScore, String answers) {
        this();
        this.student = student;
        this.quiz = quiz;
        this.score = score;
        this.maxScore = maxScore;
        this.answers = answers;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public User getStudent() { return student; }
    public void setStudent(User student) { this.student = student; }
    
    public Quiz getQuiz() { return quiz; }
    public void setQuiz(Quiz quiz) { this.quiz = quiz; }
    
    public Integer getScore() { return score; }
    public void setScore(Integer score) { this.score = score; }
    
    public Integer getMaxScore() { return maxScore; }
    public void setMaxScore(Integer maxScore) { this.maxScore = maxScore; }
    
    public String getAnswers() { return answers; }
    public void setAnswers(String answers) { this.answers = answers; }
    
    public LocalDateTime getAttemptedAt() { return attemptedAt; }
    public void setAttemptedAt(LocalDateTime attemptedAt) { this.attemptedAt = attemptedAt; }
}