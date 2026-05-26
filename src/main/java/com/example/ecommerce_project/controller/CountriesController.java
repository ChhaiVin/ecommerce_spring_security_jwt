package com.example.ecommerce_project.controller;

import com.example.ecommerce_project.dto.requestDto.CountriesRequestDto;
import com.example.ecommerce_project.dto.responseDto.CountriesResponseDto;
import com.example.ecommerce_project.service.CountriesService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/countries")
public class CountriesController {

    private final CountriesService countriesService;

    public CountriesController(CountriesService countriesService) {
        this.countriesService = countriesService;
    }

    @PostMapping
    public ResponseEntity<CountriesResponseDto> createCountry(@RequestBody CountriesRequestDto countriesRequestDto) {
        CountriesResponseDto createdCountry = countriesService.createCountry(countriesRequestDto);
        return new ResponseEntity<>(createdCountry, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<CountriesResponseDto>> getAllCountries() {
        List<CountriesResponseDto> countries = countriesService.getAllCountries();
        return ResponseEntity.ok(countries);
    }

    @GetMapping("/{code}")
    public ResponseEntity<CountriesResponseDto> getCountryByCode(@PathVariable Long code) {
        CountriesResponseDto country = countriesService.getCountryByCode(code);
        return ResponseEntity.ok(country);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CountriesResponseDto> updateCountry(
            @PathVariable Long id,
            @RequestBody CountriesRequestDto countryRequestDto) {
        CountriesResponseDto updatedCountry = countriesService.updateCountry(id, countryRequestDto);
        return ResponseEntity.ok(updatedCountry);
    }

    @DeleteMapping("/{code}")
    public ResponseEntity<String> deleteCountry(@PathVariable Long code) {
        countriesService.deleteCountry(code);
        return ResponseEntity.ok("delete success " + code);
    }

}
