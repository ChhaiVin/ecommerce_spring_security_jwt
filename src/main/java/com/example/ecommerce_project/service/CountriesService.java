package com.example.ecommerce_project.service;

import com.example.ecommerce_project.dto.requestDto.CountriesRequestDto;
import com.example.ecommerce_project.dto.responseDto.CountriesResponseDto;
import com.example.ecommerce_project.entity.Countries;

import java.util.List;

public interface CountriesService {


    CountriesResponseDto createCountry(CountriesRequestDto countriesRequestDto);

    List<CountriesResponseDto> getAllCountries();

    CountriesResponseDto getCountryByCode(Long code);

    CountriesResponseDto updateCountry(Long id, CountriesRequestDto countryRequestDto);

    void deleteCountry(Long code);

    CountriesResponseDto mapToResponse(Countries countries);

}
