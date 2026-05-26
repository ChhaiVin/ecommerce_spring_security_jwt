package com.example.ecommerce_project.service;

import com.example.ecommerce_project.dto.requestDto.MerchantRequestDto;
import com.example.ecommerce_project.dto.responseDto.MerchantResponseDto;
import com.example.ecommerce_project.entity.Merchant;

import java.util.List;

public interface MerchantService {
    MerchantResponseDto createMerchant(MerchantRequestDto merchantRequestDto);

    List<MerchantResponseDto> getAllMerchants();

    MerchantResponseDto getMerchantById(Long id);

    MerchantResponseDto updateMerchant(Long id, MerchantRequestDto merchantRequestDto);

    void deleteMerchant(Long id);

    MerchantResponseDto mapToResponse(Merchant merchant);
}
