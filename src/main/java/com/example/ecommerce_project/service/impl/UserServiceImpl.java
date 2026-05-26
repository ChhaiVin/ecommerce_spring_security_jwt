package com.example.ecommerce_project.service.impl;

import com.example.ecommerce_project.dto.requestDto.UserRequestDto;
import com.example.ecommerce_project.dto.responseDto.UserResponseDto;
import com.example.ecommerce_project.entity.Countries;
import com.example.ecommerce_project.entity.User;
import com.example.ecommerce_project.repo.CountriesRepository;
import com.example.ecommerce_project.repo.UserRepository;
import com.example.ecommerce_project.service.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final CountriesRepository countriesRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, CountriesRepository countriesRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.countriesRepository = countriesRepository;
        this.passwordEncoder = passwordEncoder;
    }


    @Override
    public UserResponseDto createUser(UserRequestDto userRequestDto) {
        if(userRepository.existsByUsername(userRequestDto.getUsername())) {
            throw new RuntimeException("Username is already in use");
        }

        User user = new User();
        user.setUsername(userRequestDto.getUsername());
        user.setGender(userRequestDto.getGender());
        user.setEmail(userRequestDto.getEmail());
        user.setPassword(passwordEncoder.encode(userRequestDto.getPassword()));

        user.setRole(userRequestDto.getRole() != null ? userRequestDto.getRole() : "USER");

        if(userRequestDto.getCountryCode() != null){
            Countries countries = countriesRepository.findById(userRequestDto.getCountryCode())
                    .orElseThrow(() -> new RuntimeException("Country not found with code: " + userRequestDto.getCountryCode()));
            user.setCountry(countries);
        }

        User savedUser = userRepository.save(user);
        return mapToResponse(savedUser);
    }

    @Override
    public List<UserResponseDto> getAllUsers() {
        List<User> user = userRepository.findAll();
        return user.stream().map(this::mapToResponse).toList();
    }

    @Override
    public UserResponseDto getUserById(Long id) {
        User user = userRepository.findById(id).orElseThrow(
                () -> new RuntimeException("User not found with id: " + id));

        return mapToResponse(user);
    }

    @Override
    public UserResponseDto updateUser(Long id, UserRequestDto userRequestDto) {
        User user =  userRepository.findById(id).orElseThrow(
                () -> new RuntimeException("User not found with id: " + id)
        );
        Countries countries = countriesRepository.findById(userRequestDto.getCountryCode())
                .orElseThrow(() -> new RuntimeException("Country not found with code: " + userRequestDto.getCountryCode()));
         user.setUsername(userRequestDto.getUsername());
         user.setGender(userRequestDto.getGender());
         user.setEmail(userRequestDto.getEmail());

        if (userRequestDto.getPassword() != null && !userRequestDto.getPassword().isEmpty()) {
            user.setPassword(passwordEncoder.encode(userRequestDto.getPassword()));
        }
         user.setRole(userRequestDto.getRole() != null ? userRequestDto.getRole() : user.getRole());
         user.setCountry(countries);

         User savedUser = userRepository.save(user);

        return mapToResponse(savedUser);
    }

    @Override
    public void deleteUser(Long id) {
        User user = userRepository.findById(id).orElseThrow(
                () -> new RuntimeException("User not found with id: " + id)
        );
        userRepository.delete(user);
    }

    @Override
    public UserResponseDto mapToResponse(User user) {
        UserResponseDto userResponseDto = new UserResponseDto();
        userResponseDto.setId(user.getId());
        userResponseDto.setUsername(user.getUsername());
        userResponseDto.setGender(user.getGender());
        userResponseDto.setEmail(user.getEmail());

        userResponseDto.setRole(user.getRole());
        userResponseDto.setCountryCode(user.getCountry() != null ? user.getCountry().getCode() : null);
        return userResponseDto;
    }

}
