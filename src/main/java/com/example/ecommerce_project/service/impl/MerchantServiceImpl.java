package com.example.ecommerce_project.service.impl;

import com.example.ecommerce_project.dto.requestDto.MerchantRequestDto;
import com.example.ecommerce_project.dto.responseDto.MerchantResponseDto;
import com.example.ecommerce_project.entity.Countries;
import com.example.ecommerce_project.entity.Merchant;
import com.example.ecommerce_project.entity.User;
import com.example.ecommerce_project.repo.CountriesRepository;
import com.example.ecommerce_project.repo.MerchantRepository;
import com.example.ecommerce_project.repo.UserRepository;
import com.example.ecommerce_project.service.MerchantService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class MerchantServiceImpl implements MerchantService {

    private final MerchantRepository merchantRepository;
    private final UserRepository userRepository;
    private final CountriesRepository countriesRepository;
    public MerchantServiceImpl(
            MerchantRepository merchantRepository,
            UserRepository userRepository,
            CountriesRepository countriesRepository)
    {
        this.merchantRepository = merchantRepository;
        this.userRepository = userRepository;
        this.countriesRepository = countriesRepository;
    }



    @Override
    public MerchantResponseDto createMerchant(MerchantRequestDto merchantRequestDto) {
        User user = userRepository.findById(merchantRequestDto.getUserId())
                .orElseThrow(()-> new RuntimeException("User not found with id: " + merchantRequestDto.getUserId()));

        Countries countries = countriesRepository.findById(merchantRequestDto.getCountryCode())
                .orElseThrow(()-> new RuntimeException("Country not found with id: " + merchantRequestDto.getCountryCode()));

        Merchant merchant = new Merchant();
        merchant.setMerchantName(merchantRequestDto.getMerchantName());
        merchant.setUser(user);
        merchant.setCountry(countries);
//        String currentDateTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
//        merchant.setCreatedAt(currentDateTime);

        Merchant  savedMerchant = merchantRepository.save(merchant);
        return mapToResponse(savedMerchant);
    }

    @Override
    public List<MerchantResponseDto> getAllMerchants() {
        List<Merchant> merchants = merchantRepository.findAll();
        return merchants.stream().map(this::mapToResponse).toList();
    }

    @Override
    public MerchantResponseDto getMerchantById(Long id) {
        Merchant merchant = merchantRepository.findById(id).orElseThrow(
                ()-> new RuntimeException("Merchant not found with id: " + id)
        );
        return mapToResponse(merchant);
    }

    @Override
    public MerchantResponseDto updateMerchant(Long id, MerchantRequestDto merchantRequestDto) {
        Merchant merchant = merchantRepository.findById(id).orElseThrow(
                ()-> new RuntimeException("Merchant not found with id: " + id)
        );

        User user = userRepository.findById(merchantRequestDto.getUserId())
                .orElseThrow(()-> new RuntimeException("User not found with id: " + merchantRequestDto.getUserId()));

        Countries countries =countriesRepository.findById(merchantRequestDto.getCountryCode())
                .orElseThrow(()-> new RuntimeException("Country not found with id: " + merchantRequestDto.getCountryCode()));

        merchant.setMerchantName(merchantRequestDto.getMerchantName());
        merchant.setUser(user);
        merchant.setCountry(countries);

        Merchant updatedMerchant = merchantRepository.save(merchant);

        return mapToResponse(updatedMerchant);
    }

    @Override
    public void deleteMerchant(Long id) {
        Merchant merchant = merchantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Merchant not found with id: " + id));
        merchantRepository.delete(merchant);

    }

    @Override
    public MerchantResponseDto mapToResponse(Merchant merchant) {
        MerchantResponseDto merchantResponseDto = new MerchantResponseDto();
        merchantResponseDto.setId(merchant.getId());
        merchantResponseDto.setMerchantName(merchant.getMerchantName());

        if (merchant.getUser() != null) {
            merchantResponseDto.setUserId(merchant.getUser().getId());
        }
        if (merchant.getCountry() != null) {
            merchantResponseDto.setCountryCode(merchant.getCountry().getCode());
        }
        return merchantResponseDto;
    }
}
