package com.sms.service;

import com.sms.dto.CourseDto;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

public interface CourseService {
    CourseDto createCourse(CourseDto courseDto);
    List<CourseDto> getAllCourses();
    CourseDto getCourseById(long courseId);

    void deleteCourseById(long courseId);
}
