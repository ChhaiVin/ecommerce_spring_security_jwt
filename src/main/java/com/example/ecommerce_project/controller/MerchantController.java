package com.example.ecommerce_project.controller;

import com.example.ecommerce_project.dto.requestDto.MerchantRequestDto;
import com.example.ecommerce_project.dto.responseDto.MerchantResponseDto;
import com.example.ecommerce_project.service.MerchantService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/merchants")
public class MerchantController {

    private final MerchantService merchantService;
    public MerchantController(MerchantService merchantService) {
        this.merchantService = merchantService;
    }

    @PostMapping
    public ResponseEntity<MerchantResponseDto> createMerchant(@RequestBody MerchantRequestDto merchantRequestDto) {
       MerchantResponseDto createdMerchant = merchantService.createMerchant(merchantRequestDto);
        return new  ResponseEntity<>(createdMerchant, HttpStatus.CREATED);

    }
    @GetMapping
    public ResponseEntity<List<MerchantResponseDto>> getAllMerchants() {
        List<MerchantResponseDto> merchants = merchantService.getAllMerchants();
        return ResponseEntity.ok(merchants);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MerchantResponseDto> getMerchantById(@PathVariable Long id) {
        MerchantResponseDto merchant = merchantService.getMerchantById(id);
        return ResponseEntity.ok(merchant);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MerchantResponseDto> updateMerchant(
            @PathVariable Long id,
            @RequestBody MerchantRequestDto merchantRequestDto) {
        MerchantResponseDto updatedMerchant = merchantService.updateMerchant(id, merchantRequestDto);
        return ResponseEntity.ok(updatedMerchant);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteMerchant(@PathVariable Long id) {
        merchantService.deleteMerchant(id);
        return ResponseEntity.ok("Merchant deleted successfully with id: " + id);
    }
}

