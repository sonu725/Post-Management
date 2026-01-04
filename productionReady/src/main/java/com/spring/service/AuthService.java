package com.spring.service;

import com.spring.dtos.LoginDtos;
import com.spring.enitiy.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public String login(LoginDtos loginDtos) {

        Authentication authenticate = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginDtos.getEmail(), loginDtos.getPassword())
        );

        User user = (User) authenticate.getPrincipal();
        return this.jwtService.generateToken(user);
    }
}
