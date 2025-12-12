package com.example.assignment.repository;

import com.example.assignment.entity.UserCourseEnrollment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserCourseEnrollmentRepository extends JpaRepository<UserCourseEnrollment, Long> {
    Optional<UserCourseEnrollment> findByUserIdAndCourseId(Long userId, Long courseId);
}
