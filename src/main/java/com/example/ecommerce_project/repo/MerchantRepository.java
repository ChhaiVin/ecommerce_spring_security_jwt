package com.example.ecommerce_project.repo;

import com.example.ecommerce_project.entity.Merchant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MerchantRepository extends JpaRepository<Merchant, Long> {



}
