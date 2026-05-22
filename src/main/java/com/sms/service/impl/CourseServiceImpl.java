package com.sms.service.impl;

import com.sms.dto.CourseDto;
import com.sms.entity.Course;
import com.sms.exception.ResourceNotFoundException;
import com.sms.mapper.CourseMapper;
import com.sms.repository.CourseRepository;
import com.sms.service.CourseService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class CourseServiceImpl implements CourseService {
    private final CourseRepository courseRepository;

    public CourseServiceImpl(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    public CourseDto createCourse(CourseDto courseDto) {
        Course course = new Course();
        BeanUtils.copyProperties(courseDto, course);

        Course savedCourse = courseRepository.save(course);

        return CourseMapper.mapCourseToCourseDto(savedCourse);
    }

    @Override
    public List<CourseDto> getAllCourses() {
        List<CourseDto> courseDtos = courseRepository.findAll()
                .stream()
                .map(CourseMapper::mapCourseToCourseDto)
                .toList();
        return courseDtos;
    }

    @Override
    public CourseDto getCourseById(long courseId) {
        Course course = courseRepository.findById(courseId).orElseThrow(() -> new ResourceNotFoundException("Course not found with id " + courseId));
        return CourseMapper.mapCourseToCourseDto(course);
    }

    @Override
    public void deleteCourseById(long courseId) {
        Course course = courseRepository.findById(courseId).orElseThrow(() -> new ResourceNotFoundException("Course not found with id " + courseId));
        courseRepository.delete(course);
    }
}
