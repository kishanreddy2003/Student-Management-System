package com.sms;

import com.sms.dto.AddressDto;
import com.sms.dto.CourseDto;
import com.sms.dto.StudentDto;
import com.sms.dto.UpdateProfileDto;
import com.sms.entity.Address;
import com.sms.entity.Course;
import com.sms.entity.Student;
import com.sms.enums.AddressType;
import com.sms.exception.ResourceNotFoundException;
import com.sms.repository.AddressRepository;
import com.sms.repository.CourseRepository;
import com.sms.repository.StudentRepository;
import com.sms.service.StudentService;
import com.sms.service.impl.StudentServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class StudentServiceTest {
    @Mock
    private StudentRepository studentRepository;

    @Mock
    private AddressRepository addressRepository;

    @Mock
    private CourseRepository courseRepository;

    @InjectMocks
    private StudentServiceImpl studentService;

    private Student student;
    private Course course;

    @BeforeEach
    void setUp() {

        student = new Student();
        student.setId(1L);
        student.setName("Kishan");
        student.setEmail("kishan@gmail.com");
        student.setPhoneNumber("9999999999");

        course = new Course();
        course.setId(1L);
        course.setCourseType("Online");
        //course.setTitle("Java");

        student.setCourses(new HashSet<>());
        student.setAddresses(new ArrayList<>());
    }

    @Test
    void testCreateStudent() {

        AddressDto addressDto = new AddressDto();
        addressDto.setAddressLine1("BTM");
        addressDto.setCity("Bangalore");
        addressDto.setState("Karnataka");
        addressDto.setPinCode("560001");
        addressDto.setType(AddressType.CURRENT);


        StudentDto studentDto = new StudentDto();
        studentDto.setName("Kishan");
        studentDto.setEmail("kishan@gmail.com");
        studentDto.setAddresses(List.of(addressDto));

        when(studentRepository.save(any(Student.class)))
                .thenReturn(student);

        StudentDto result = studentService.createStudent(studentDto);

        assertNotNull(result);

        verify(studentRepository, times(1))
                .save(any(Student.class));
    }
    @Test
    void testUpdateStudentProfile() {

        AddressDto addressDto = new AddressDto();
        addressDto.setAddressLine1("Marathahalli");
        addressDto.setCity("Bangalore");
        addressDto.setState("Karnataka");
        addressDto.setPinCode("560037");
        addressDto.setType(AddressType.PERMANENT);

        UpdateProfileDto dto = new UpdateProfileDto();
        dto.setEmail("updated@gmail.com");
        dto.setPhoneNumber("8888888888");
        dto.setFatherName("Ramesh");
        dto.setMotherName("Sita");
        dto.setAddresses(List.of(addressDto));

        when(studentRepository.findById(1L))
                .thenReturn(Optional.of(student));

        when(studentRepository.save(any(Student.class)))
                .thenReturn(student);

        StudentDto result =
                studentService.updateStudentProfile(1L, dto);

        assertNotNull(result);

        verify(studentRepository).findById(1L);
        verify(studentRepository).save(any(Student.class));
    }
}
