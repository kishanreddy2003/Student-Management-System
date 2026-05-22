package com.sms.service.impl;

import com.sms.dto.APIResponse;
import com.sms.dto.UserDto;
import com.sms.entity.User;
import com.sms.repository.UserRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements com.sms.service.AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    public AuthServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public APIResponse<String> register(UserDto userDto) {
        APIResponse<String> response = new APIResponse<>();

        if (userRepository.existsByUsername(userDto.getUsername())) {
            response.setMessage("Username is already taken!");
            response.setData("Registration Failed");
            response.setStatus(500);
            return response;
        }
        if (userRepository.existsByEmail(userDto.getEmail())) {
            response.setMessage("Email is already taken!");
            response.setData("Registration Failed");
            response.setStatus(500);
            return response;
        }
        User user = new User();
        BeanUtils.copyProperties(userDto, user);
        user.setPassword(passwordEncoder.encode(userDto.getPassword()));
        userRepository.save(user);
        response.setMessage("Registration Successful");
        response.setData("One User has been registered");
        response.setStatus(201);
        return response;
    }
}
