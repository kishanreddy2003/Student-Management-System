package com.sms.dto;

import lombok.Data;

@Data
public class APIResponse<T> {
    private String message;
    private T data;
    private int status;
}
