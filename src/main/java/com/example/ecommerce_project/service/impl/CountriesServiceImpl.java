package com.example.ecommerce_project.service.impl;

import com.example.ecommerce_project.dto.requestDto.CountriesRequestDto;
import com.example.ecommerce_project.dto.responseDto.CountriesResponseDto;
import com.example.ecommerce_project.entity.Countries;
import com.example.ecommerce_project.repo.CountriesRepository;
import com.example.ecommerce_project.service.CountriesService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CountriesServiceImpl implements CountriesService {
    private final CountriesRepository countriesRepository;
    public CountriesServiceImpl(CountriesRepository countriesRepository) {
        this.countriesRepository = countriesRepository;
    }

    @Override
    public CountriesResponseDto createCountry(CountriesRequestDto countriesRequestDto) {
            Countries country = new Countries();
            country.setName(countriesRequestDto.getName());
            country.setCountriesName(countriesRequestDto.getCountriesName());

            Countries savedCountry = countriesRepository.save(country);

        return mapToResponse(savedCountry);
    }

    @Override
    public List<CountriesResponseDto> getAllCountries() {

        List<Countries> countriesList = countriesRepository.findAll();

        return countriesList.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public CountriesResponseDto getCountryByCode(Long code) {
        Countries country = countriesRepository.findById(code)
                .orElseThrow(() -> new RuntimeException("Country not found with code: " + code));

        return mapToResponse(country);
    }

    @Override
    public CountriesResponseDto updateCountry(Long id, CountriesRequestDto countryRequestDto) {
        Countries existingCountry = countriesRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Country not found with id: " + id));


        existingCountry.setName(countryRequestDto.getName());
        existingCountry.setCountriesName(countryRequestDto.getCountriesName());

        Countries updatedCountry = countriesRepository.save(existingCountry);

        return mapToResponse(updatedCountry);
    }

    @Override
    public void deleteCountry(Long code) {
        if (!countriesRepository.existsById(code)) {
            throw new RuntimeException("Country not found with code: " + code);
        }
        countriesRepository.deleteById(code);
    }

    @Override
    public CountriesResponseDto mapToResponse(Countries countries) {
        CountriesResponseDto responseDto = new CountriesResponseDto();
        responseDto.setCode(countries.getCode());
        responseDto.setName(countries.getName());
        responseDto.setCountriesName(countries.getCountriesName());
        return responseDto;
    }
}
