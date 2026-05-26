package com.example.ecommerce_project.service;

import com.example.ecommerce_project.dto.LoginRequestDto;
import com.example.ecommerce_project.dto.RegisterRequestDto;
import com.example.ecommerce_project.entity.Countries;
import com.example.ecommerce_project.entity.User;
import com.example.ecommerce_project.repo.CountriesRepository;
import com.example.ecommerce_project.repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CountriesRepository countriesRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtService;

    public void register(RegisterRequestDto dto) {

        if (userRepository.existsByUsername(dto.getUsername())) {
            throw new RuntimeException("Username is already in use");
        }

        User user = new User();

        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setGender(dto.getGender());
        Countries country = countriesRepository
                .findById(dto.getCountriesCode())
                .orElseThrow(() -> new RuntimeException("Country not found of id " + dto.getCountriesCode()));

        user.setCountry(country);

        if (dto.getRole() == null || dto.getRole().isEmpty()) {
            user.setRole("USER");
        } else {
            user.setRole(dto.getRole());
        }

        userRepository.save(user);
    }

    public String login(LoginRequestDto  loginRequestDto) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequestDto.getUsername(),
                        loginRequestDto.getPassword()
                )
        );
        User user = userRepository.findByUsername(loginRequestDto.getUsername()).orElseThrow(
                () -> new RuntimeException("Username not found")
        );

      return jwtService.generateToken(user);
    }

}
