package com.sms.dto;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserDto {
    private Long id;

    @NotNull
    private String name;

    @NotNull
    @Size(min=2,message = "At least username should be minimum 2 characters")
    private String username;

    @NotNull
    @Email(message = "Enter valid email")
    private String email;

    @NotNull
    private String password;

    @NotNull
    private String role;
}
