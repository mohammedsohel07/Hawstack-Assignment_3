package com.example.assignment.service;

import com.example.assignment.entity.Lesson;
import com.example.assignment.entity.UserCourseEnrollment;
import com.example.assignment.repository.LessonRepository;
import com.example.assignment.repository.UserCourseEnrollmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CourseService {

    private final UserCourseEnrollmentRepository enrollmentRepo;
    private final LessonRepository lessonRepo;

    public CourseService(UserCourseEnrollmentRepository enrollmentRepo, LessonRepository lessonRepo) {
        this.enrollmentRepo = enrollmentRepo;
        this.lessonRepo = lessonRepo;
    }

    @Transactional
    public String enroll(Long userId, Long courseId) {
        if (enrollmentRepo.findByUserIdAndCourseId(userId, courseId).isPresent()) {
            return "User already enrolled";
        }
        UserCourseEnrollment e = new UserCourseEnrollment();
        e.setUserId(userId);
        e.setCourseId(courseId);
        enrollmentRepo.save(e);
        return "Enrolled successfully";
    }

    public boolean isEnrolled(Long userId, Long courseId) {
        return enrollmentRepo.findByUserIdAndCourseId(userId, courseId).isPresent();
    }

    public List<Lesson> getLessonsForCourse(Long courseId) {
        return lessonRepo.findByCourseId(courseId);
    }

    public List<Lesson> getLessonsIfEnrolled(Long userId, Long courseId) throws NotEnrolledException {
        if (!isEnrolled(userId, courseId)) {
            throw new NotEnrolledException("User not enrolled in course");
        }
        return getLessonsForCourse(courseId);
    }

    // helper to preload some lessons for demo
    @Transactional
    public void preloadLessons() {
        if (lessonRepo.count() == 0) {
            lessonRepo.save(new Lesson(10L, "Introduction"));
            lessonRepo.save(new Lesson(10L, "Variables"));
            lessonRepo.save(new Lesson(10L, "Control Flow"));
            lessonRepo.save(new Lesson(20L, "Getting Started"));
            lessonRepo.save(new Lesson(20L, "Advanced Topics"));
        }
    }

    public static class NotEnrolledException extends Exception {
        public NotEnrolledException(String msg) { super(msg); }
    }
}
