package com.sms.dto;

import com.sms.entity.Student;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;
@Data
public class CourseDto {
    private Long id;

    private String courseName;

    private String description;

    private String courseType;

    private Integer duration;

    private String topics;

   // private Set<Student> students = new HashSet<>();
}
