package com.springboot.dto;

import lombok.Data;

@Data
public class UserRegisterRequest {
    private String name;
    private String displayName;
    private String email;
    private String password;
    private String confirmPassword;
    // Profile Image ကို MultipartFile နဲ့ လက်ခံမယ်
}
