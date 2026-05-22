package com.sms.dto;

import com.sms.entity.Student;
import com.sms.enums.AddressType;
import jakarta.persistence.*;
import lombok.*;
@Data
public class AddressDto {
    private Long id;

    private String addressLine1;

    private String city;

    private String state;

    private String pinCode;

    private AddressType type;

    private Student student;
}
