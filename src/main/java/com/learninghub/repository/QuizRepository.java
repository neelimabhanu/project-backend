package com.learninghub.repository;

import com.learninghub.model.Module;
import com.learninghub.model.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface QuizRepository extends JpaRepository<Quiz, Long> {
    Optional<Quiz> findByModule(Module module);
    Optional<Quiz> findByModuleId(Long moduleId); // Add this method
}