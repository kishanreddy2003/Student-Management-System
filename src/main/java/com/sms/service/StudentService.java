package com.sms.service;

import com.sms.dto.CourseDto;
import com.sms.dto.StudentDto;
import com.sms.dto.UpdateProfileDto;

import java.util.List;
import java.util.Set;

public interface StudentService {
    StudentDto createStudent(StudentDto studentDto);
    StudentDto updateStudentProfile(Long studentId, UpdateProfileDto updateProfileDto);

    StudentDto searchStudents(String name);

    List<StudentDto> getStudentsByCourse(long courseId);

    void leaveCourse(long studentId, long courseId);

    void assignCourseToStudent(Long studentId, Long courseId);

    public Set<CourseDto> getMyCourses(long studentId);
}
