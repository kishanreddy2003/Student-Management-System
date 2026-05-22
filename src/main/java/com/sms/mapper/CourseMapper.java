package com.sms.mapper;

import com.sms.dto.CourseDto;
import com.sms.entity.Course;

public class CourseMapper {

    public static CourseDto mapCourseToCourseDto(Course course) {
        CourseDto dto = new CourseDto();
        dto.setId(course.getId());
        dto.setCourseName(course.getCourseName());
        dto.setCourseType(course.getCourseType());
        dto.setDuration(course.getDuration());
        dto.setDescription(course.getDescription());
        dto.setTopics(course.getTopics());

        return dto;
    }
    public static Course mapCourseDtoToCourse(CourseDto courseDto) {
        Course course = new Course();
        course.setId(courseDto.getId());
        course.setCourseName(courseDto.getCourseName());
        course.setCourseType(courseDto.getCourseType());
        course.setDuration(courseDto.getDuration());
        course.setDescription(courseDto.getDescription());
        course.setTopics(courseDto.getTopics());
        return course;
    }
}
