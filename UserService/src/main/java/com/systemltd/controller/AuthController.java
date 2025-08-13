package com.systemltd.controller;

import com.systemltd.dto.user.LoginRequestDto;
import com.systemltd.dto.user.LoginResponseDto;
import com.systemltd.dto.user.SignupRequestDto;
import com.systemltd.services.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/signup")
    public String signnup(@RequestBody SignupRequestDto request)
    {
        return authService.signup(request);
    }

    @PostMapping("/login")
    public LoginResponseDto login(@RequestBody LoginRequestDto request){
        return authService.login(request);
    }

}
