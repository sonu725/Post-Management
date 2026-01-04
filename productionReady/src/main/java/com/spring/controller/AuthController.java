package com.spring.controller;

import com.spring.dtos.LoginDtos;
import com.spring.dtos.SignUpDtos;
import com.spring.dtos.UserDto;
import com.spring.service.AuthService;
import com.spring.service.UserServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/auth/api")
@RequiredArgsConstructor
public class AuthController {

        private final UserServiceImpl userService;
        private final AuthService authService;
        @PostMapping("/")
        ResponseEntity<UserDto> signup(@RequestBody SignUpDtos signUp){

            UserDto userDto = this.userService.signUp(signUp);
            return new ResponseEntity<>(userDto, HttpStatus.OK);
        }
        @PostMapping("/login")
        ResponseEntity<String> login(@RequestBody LoginDtos loginDtos){

            String token = authService.login(loginDtos);
            return ResponseEntity.ok(token);
        }
}
