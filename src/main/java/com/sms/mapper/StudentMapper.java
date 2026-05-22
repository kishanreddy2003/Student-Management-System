package com.sms.mapper;

import com.sms.dto.AddressDto;
import com.sms.dto.StudentDto;
import com.sms.entity.Address;
import com.sms.entity.Student;

import java.util.List;
import java.util.stream.Collectors;

public class StudentMapper {
    public static StudentDto convertEntityToDto(Student student) {
        StudentDto dto = new StudentDto();
        dto.setId(student.getId());
        dto.setName(student.getName());
        dto.setEmail(student.getEmail());
        dto.setGender(student.getGender());
        dto.setDateOfBirth(student.getDateOfBirth());
        dto.setStudentCode(student.getStudentCode());
        dto.setFatherName(student.getFatherName());
        dto.setMotherName(student.getMotherName());
        dto.setPhoneNumber(student.getPhoneNumber());

        List<AddressDto> addressDto = student.getAddresses().stream()
                .map(AddressMapper::convertEntityToDto)
                .collect(Collectors.toList());

        dto.setAddresses(addressDto);
        return dto;
    }
    public static Student convertDtoToEntity(StudentDto studentDto) {
        Student student = new Student();
        student.setId(studentDto.getId());
        student.setName(studentDto.getName());
        student.setEmail(studentDto.getEmail());
        student.setGender(studentDto.getGender());
        student.setDateOfBirth(studentDto.getDateOfBirth());
        student.setStudentCode(studentDto.getStudentCode());
        student.setFatherName(studentDto.getFatherName());
        student.setMotherName(studentDto.getMotherName());
        student.setPhoneNumber(studentDto.getPhoneNumber());
        if (studentDto.getAddresses() != null) {

            List<Address> addresses = studentDto.getAddresses().stream()
                    .map(AddressMapper::convertDtoToEntity)
                    .collect(Collectors.toList());

            addresses.forEach(address -> address.setStudent(student));

            student.setAddresses(addresses);
        }
        return student;
    }
}
