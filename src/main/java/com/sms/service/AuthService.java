package com.sms.service;

import com.sms.dto.APIResponse;
import com.sms.dto.UserDto;

public interface AuthService {
    APIResponse<String> register(UserDto userDto);
}
