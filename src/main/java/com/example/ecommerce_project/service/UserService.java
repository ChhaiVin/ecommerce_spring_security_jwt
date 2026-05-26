package com.example.ecommerce_project.service;

import com.example.ecommerce_project.dto.requestDto.UserRequestDto;
import com.example.ecommerce_project.dto.responseDto.UserResponseDto;
import com.example.ecommerce_project.entity.User;

import java.util.List;

public interface UserService {

    UserResponseDto createUser(UserRequestDto userRequestDto);

    List<UserResponseDto> getAllUsers();

    UserResponseDto getUserById(Long id);

    UserResponseDto updateUser(Long id,UserRequestDto userRequestDto);

    void deleteUser(Long id);

    UserResponseDto mapToResponse(User user);
}
