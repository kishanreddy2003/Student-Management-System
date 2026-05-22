package com.sms.controller;

import com.sms.dto.APIResponse;
import com.sms.dto.CourseDto;
import com.sms.dto.StudentDto;
import com.sms.dto.UpdateProfileDto;
import com.sms.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/api/v1/student")
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PutMapping("/update/{studentId}")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<?> updateStudent(@PathVariable Long studentId, @RequestBody UpdateProfileDto dto)
    {
        StudentDto studentProfile = studentService.updateStudentProfile(studentId, dto);
        APIResponse<StudentDto> response = new APIResponse<>();
        response.setMessage("Student updated successfully");
        response.setData(studentProfile);
        response.setStatus(200);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    // Leave Course
    @DeleteMapping("/{studentId}/courses/{courseId}")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<?> leaveCourse(@PathVariable long studentId,@PathVariable long courseId){
        studentService.leaveCourse(studentId,courseId);
        APIResponse<String> response = new APIResponse<>();
        response.setMessage("Course deleted successfully");
        response.setData("Successfully leave the course");
        response.setStatus(200);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
    // View My Courses
    @GetMapping("/{studentId}/courses")
    @PreAuthorize("hasRole('STUDENT')")
    public ResponseEntity<?> getMyCourses(@PathVariable long studentId){
        Set<CourseDto> myCourses = studentService.getMyCourses(studentId);
        APIResponse<CourseDto> response = new APIResponse<>();
        response.setMessage("My Courses");
        response.setData((CourseDto) myCourses);
        response.setStatus(200);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
