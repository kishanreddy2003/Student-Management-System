package com.sms.service.impl;

import com.sms.dto.AddressDto;
import com.sms.dto.CourseDto;
import com.sms.dto.StudentDto;
import com.sms.dto.UpdateProfileDto;
import com.sms.entity.Address;
import com.sms.entity.Course;
import com.sms.entity.Student;
import com.sms.exception.DuplicateResourceException;
import com.sms.exception.ResourceNotFoundException;
import com.sms.mapper.CourseMapper;
import com.sms.mapper.StudentMapper;
import com.sms.repository.AddressRepository;
import com.sms.repository.CourseRepository;
import com.sms.repository.StudentRepository;
import com.sms.service.StudentService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final AddressRepository addressRepository;
    private final CourseRepository courseRepository;
    public StudentServiceImpl(StudentRepository studentRepository, AddressRepository addressRepository, CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.addressRepository = addressRepository;
        this.courseRepository = courseRepository;
    }

    @Override
    public StudentDto createStudent(StudentDto studentDto) {

        if(studentRepository.existsByEmail(
                studentDto.getEmail())){

            throw new DuplicateResourceException(
                    "Email already exists");
        }

        if(studentRepository.existsByPhoneNumber(
                studentDto.getPhoneNumber())){

            throw new DuplicateResourceException(
                    "Phone Number already exists");
        }

        if(studentRepository.existsByStudentCode(
                studentDto.getStudentCode())){

            throw new DuplicateResourceException(
                    "Student Code already exists");
        }

        Student student = new Student();
        BeanUtils.copyProperties(studentDto, student);

        List<Address> addresses = studentDto.getAddresses().stream()
                .map(addressDto -> {
                    Address address = new Address();
                    address.setAddressLine1(addressDto.getAddressLine1());
                    address.setCity(addressDto.getCity());
                    address.setState(addressDto.getState());
                    address.setPinCode(addressDto.getPinCode());
                    address.setType(addressDto.getType());
                    address.setStudent(student);
                    return address;
                })
                .toList();

        student.setAddresses(addresses);
        Student saved = studentRepository.save(student);
        BeanUtils.copyProperties(saved, studentDto);
        return studentDto;
    }

    @Override
    public StudentDto updateStudentProfile(Long studentId,
                                           UpdateProfileDto updateProfileDto) {

        // Fetch student
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Student not found with ID: " + studentId));


        // Update profile fields
        student.setEmail(updateProfileDto.getEmail());
        student.setPhoneNumber(updateProfileDto.getPhoneNumber());
        student.setFatherName(updateProfileDto.getFatherName());
        student.setMotherName(updateProfileDto.getMotherName());

        // Handle address
        List<Address> updatedAddresses = new ArrayList<>();

        if (updateProfileDto.getAddresses() != null) {

            for (AddressDto addressDto :
                    updateProfileDto.getAddresses()) {

                Address address;

                if (addressDto.getId() != null) {

                    address = addressRepository
                            .findById(addressDto.getId())
                            .orElseThrow(() ->
                                    new ResourceNotFoundException(
                                            "Address not found with ID: "
                                                    + addressDto.getId()));

                } else {

                    // New Address
                    address = new Address();
                }

                // Update Address Fields
                address.setAddressLine1(
                        addressDto.getAddressLine1());

                address.setCity(addressDto.getCity());

                address.setState(addressDto.getState());

                address.setPinCode(addressDto.getPinCode());

                address.setType(addressDto.getType());

                // Set relationship
                address.setStudent(student);

                updatedAddresses.add(address);
            }
        }

        // Remove old addresses
        // not present in request
        student.getAddresses().clear();

        // Add updated/new addresses
        student.getAddresses().addAll(updatedAddresses);

        // Save student
        Student updatedStudent =
                studentRepository.save(student);

        return StudentMapper.convertEntityToDto(updatedStudent);
    }

//    @Override
//    public StudentDto updateStudentProfile(Long studentId, UpdateProfileDto updateProfileDto) {
//        Student student = studentRepository.findById(studentId).orElseThrow(() -> new ResourceNotFoundException("Student not found with ID:" + studentId));
//
//        student.setEmail(updateProfileDto.getEmail());
//        student.setPhoneNumber(updateProfileDto.getPhoneNumber());
//        student.setFatherName(updateProfileDto.getFatherName());
//        student.setMotherName(updateProfileDto.getMotherName());
//
//        student.getAddresses().clear();
//
//        for (AddressDto addressDto:updateProfileDto.getAddresses()){
//            Address address = new Address();
//            address.setAddressLine1(addressDto.getAddressLine1());
//            address.setCity(addressDto.getCity());
//            address.setState(addressDto.getState());
//            address.setPinCode(addressDto.getPinCode());
//            address.setType(addressDto.getType());
//            address.setStudent(student);
//
//            student.getAddresses().add(address);
//        }
//
//        Student updatedStudent = studentRepository.save(student);
//
//        return StudentMapper.convertEntityToDto(updatedStudent);
//    }

    @Override
    public StudentDto searchStudents(String name) {

        Student student = studentRepository.findByNameContainingIgnoreCase(name).orElseThrow(() -> new ResourceNotFoundException("Student not found with name: " + name));

        return StudentMapper.convertEntityToDto(student);
    }

    @Override
    public List<StudentDto> getStudentsByCourse(long courseId) {
        Course course = courseRepository.findById(courseId).orElseThrow(() -> new ResourceNotFoundException("Course not found with ID: " + courseId));

        List<StudentDto> studentDtos = course.getStudents().stream()
                .map(StudentMapper::convertEntityToDto)
                .toList();

        return studentDtos;
    }

    @Override
    public void leaveCourse(long studentId, long courseId) {
        Student student = studentRepository.findById(studentId).orElseThrow(() -> new ResourceNotFoundException("Student not found with ID: " + studentId));
        Course course = courseRepository.findById(courseId).orElseThrow(() -> new ResourceNotFoundException("Course not found with ID: " + courseId));

        student.getCourses().remove(course);
        studentRepository.save(student);
    }

    @Override
    public void assignCourseToStudent(Long studentId, Long courseId) {
        Student student = studentRepository.findById(studentId).orElseThrow(() -> new ResourceNotFoundException("Student not found with ID: " + studentId));
        Course course = courseRepository.findById(courseId).orElseThrow(() -> new ResourceNotFoundException("Course not found with ID: " + courseId));

        student.getCourses().add(course);
        studentRepository.save(student);
    }

    @Override
    public Set<CourseDto> getMyCourses(long studentId) {
        Student student = studentRepository.findById(studentId).orElseThrow(() -> new ResourceNotFoundException("Student not found with ID: " + studentId));

        Set<CourseDto> courseDtos = student.getCourses().stream()
                .map(CourseMapper::mapCourseToCourseDto)
                .collect(Collectors.toSet());

        return courseDtos;
    }


}
