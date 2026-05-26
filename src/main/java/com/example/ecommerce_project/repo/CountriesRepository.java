package com.example.ecommerce_project.repo;

import com.example.ecommerce_project.entity.Countries;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CountriesRepository extends JpaRepository<Countries, Long> {
}
