package com.learninghub.repository;

import com.learninghub.model.Course;
import com.learninghub.model.Enrollment;
import com.learninghub.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    Optional<Enrollment> findByStudentAndCourse(User student, Course course);
    List<Enrollment> findByStudent(User student);
    List<Enrollment> findByCourse(Course course);
    Integer countByCourse(Course course);
    Boolean existsByStudentAndCourse(User student, Course course);
}