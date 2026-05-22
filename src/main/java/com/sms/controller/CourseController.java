package com.sms.controller;

import com.sms.dto.APIResponse;
import com.sms.dto.CourseDto;
import com.sms.entity.Course;
import com.sms.repository.CourseRepository;
import com.sms.service.CourseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping("/getAll")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<?> getAllCourses() {
        List<CourseDto> allCourses = courseService.getAllCourses();
        APIResponse<List<CourseDto>> response = new APIResponse<>();
        response.setMessage("Course List");
        response.setData(allCourses);
        response.setStatus(200);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
    @GetMapping("/{courseId}")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<?> getCourseByCourseId(@PathVariable long courseId) {
        CourseDto courseDto = courseService.getCourseById(courseId);
        APIResponse<CourseDto> response = new APIResponse<>();
        response.setMessage("Course Details");
        response.setData(courseDto);
        response.setStatus(200);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
