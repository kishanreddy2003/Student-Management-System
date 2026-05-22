package com.sms.controller;

import com.sms.dto.APIResponse;
import com.sms.dto.CourseDto;
import com.sms.dto.StudentDto;
import com.sms.service.CourseService;
import com.sms.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/admin")
public class AdminController {
    private final StudentService studentService;
    private final CourseService courseService;
    public AdminController(StudentService studentService, CourseService courseService) {
        this.studentService = studentService;
        this.courseService = courseService;
    }

    @PostMapping("students/create")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> createStudent(@Valid @RequestBody StudentDto studentDto)
    {
        StudentDto student = studentService.createStudent(studentDto);
        APIResponse<StudentDto> response = new APIResponse<>();
        response.setMessage("Student created successfully");
        response.setData(student);
        response.setStatus(201);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    @PostMapping("courses/create")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> createCourse(@RequestBody CourseDto dto) {
        CourseDto course = courseService.createCourse(dto);
        APIResponse<CourseDto> response = new APIResponse<>();
        response.setMessage("Course Created");
        response.setData(course);
        response.setStatus(201);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    @PostMapping("students/search")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> searchStudentByName(@RequestParam String name)
    {
        StudentDto dto = studentService.searchStudents(name);
        APIResponse<StudentDto> response = new APIResponse<>();
        response.setMessage("Student found successfully");
        response.setData(dto);
        response.setStatus(200);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
    // Get Students By Course
    @GetMapping("/courses/{courseId}/students")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> getStudentsByCourse(@PathVariable long courseId){
        List<StudentDto> students = studentService.getStudentsByCourse(courseId);
        APIResponse<List<StudentDto>> response = new APIResponse<>();
        response.setMessage("Student found successfully");
        response.setData(students);
        response.setStatus(200);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
    // Assign Course To Student
    @PostMapping("/students/{studentId}/courses/{courseId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> assignCourseToStudent(@PathVariable long studentId, @PathVariable long courseId){
        studentService.assignCourseToStudent(studentId,courseId);
        APIResponse<String> response = new APIResponse<>();
        response.setMessage("Course assigned successfully");
        response.setData("Successfully assigned the course");
        response.setStatus(200);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping("/{courseId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> deleteCourseById(@PathVariable long courseId) {
        courseService.deleteCourseById(courseId);
        APIResponse<String> response = new APIResponse<>();
        response.setMessage("Course Deleted");
        response.setData("No Content");
        response.setStatus(204);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(response);
    }
}
