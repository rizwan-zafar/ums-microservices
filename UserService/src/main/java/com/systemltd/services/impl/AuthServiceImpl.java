package com.systemltd.services.impl;

import com.systemltd.dto.user.LoginRequestDto;
import com.systemltd.dto.user.LoginResponseDto;
import com.systemltd.dto.user.SignupRequestDto;
import com.systemltd.enums.Role;
import com.systemltd.entities.User;
import com.systemltd.repository.UserRepository;
import com.systemltd.services.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import com.systemltd.utils.JwtUtil;
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    private final JwtUtil jwtUtil;

    @Override
    public String signup(SignupRequestDto request) {
        User user=User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(request.getRole() != null ? request.getRole() : Role.ROLE_USER)
                .build();
        userRepository.save(user);
        return "User Registered Successfully";
    }

    @Override
    public LoginResponseDto login(LoginRequestDto request) {
       User user=userRepository.findByEmail(request.getEmail())
               .orElseThrow(()->new RuntimeException("Invalid Email Password"));
       if(!passwordEncoder.matches(request.getPassword(),user.getPassword()))
       {
           throw new RuntimeException("Invalid Email password");
       }
        String token = jwtUtil.generateToken(user.getEmail(),user.getRole().name());

       return new LoginResponseDto("User Authenticated",token);

    }


}
