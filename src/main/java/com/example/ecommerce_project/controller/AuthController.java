package com.example.ecommerce_project.controller;


import com.example.ecommerce_project.dto.AuthResponseDto;
import com.example.ecommerce_project.dto.LoginRequestDto;
import com.example.ecommerce_project.dto.RegisterRequestDto;
import com.example.ecommerce_project.entity.User;
import com.example.ecommerce_project.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    AuthService  authService;

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequestDto user){
        authService.register(user);
        return "Register Success";
    }

    @PostMapping("/login")
    public AuthResponseDto login(@RequestBody LoginRequestDto  loginRequestDto){
        return new AuthResponseDto(authService.login(loginRequestDto));
    }
}
