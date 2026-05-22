package com.sms.dto;

import lombok.Data;

import java.util.List;

@Data
public class UpdateProfileDto {
    private String email;
    private String phoneNumber;
    private String fatherName;
    private String motherName;
    private List<AddressDto> addresses;
}