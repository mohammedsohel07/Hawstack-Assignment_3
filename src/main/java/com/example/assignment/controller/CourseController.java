package com.example.assignment.controller;

import com.example.assignment.entity.Lesson;
import com.example.assignment.service.CourseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.PostConstruct;
import java.util.List;

@RestController
public class CourseController {

    private final CourseService service;

    public CourseController(CourseService service) {
        this.service = service;
    }

    @PostConstruct
    public void init() {
        service.preloadLessons();
    }

    // Enroll endpoint to allow testing
    @PostMapping("/courses/{courseId}/enroll")
    public ResponseEntity<String> enroll(@PathVariable Long courseId, @RequestParam Long userId) {
        String res = service.enroll(userId, courseId);
        return ResponseEntity.ok(res);
    }

    // GET /courses/{courseId}/lessons?userId=1
    @GetMapping("/courses/{courseId}/lessons")
    public ResponseEntity<?> getLessons(@PathVariable Long courseId, @RequestParam Long userId) {
        try {
            List<Lesson> lessons = service.getLessonsIfEnrolled(userId, courseId);
            return ResponseEntity.ok(lessons);
        } catch (CourseService.NotEnrolledException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("User is not enrolled in this course");
        }
    }
}
