package com.spring.service;

import com.spring.dtos.LoginDtos;
import com.spring.dtos.SignUpDtos;
import com.spring.dtos.UserDto;
import com.spring.enitiy.User;
import com.spring.exceptionHandler.ResourceNotFoundException;
import com.spring.repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;


@RequiredArgsConstructor
@Service
public class UserServiceImpl implements UserDetailsService {

    private final UserRepo userRepo;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return this.userRepo.findByEmail(username).orElseThrow(()->new ResourceNotFoundException("User is not available by this username: "+username));
    }

    public UserDto signUp(SignUpDtos signUp) {

        Optional<User> user = this.userRepo.findByEmail(signUp.getEmail());
        if(user.isPresent()){

            throw new BadCredentialsException("user is already present with this email: "+signUp.getEmail());

        }

        User toCreateUser = this.modelMapper.map(signUp, User.class);
        toCreateUser.setPassword(passwordEncoder.encode(signUp.getPassword()));
        User save = this.userRepo.save(toCreateUser);
        return this.modelMapper.map(save,UserDto.class);
    }

}