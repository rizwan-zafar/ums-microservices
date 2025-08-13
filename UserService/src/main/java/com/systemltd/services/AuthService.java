package com.systemltd.services;

import com.systemltd.dto.user.LoginRequestDto;
import com.systemltd.dto.user.LoginResponseDto;
import com.systemltd.dto.user.SignupRequestDto;

public interface AuthService {
    String signup(SignupRequestDto request);
    LoginResponseDto login(LoginRequestDto request);
}
