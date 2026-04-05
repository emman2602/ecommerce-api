package com.aledul.ecommerce_api.service;

import com.aledul.ecommerce_api.dto.BrandRequestDTO;
import com.aledul.ecommerce_api.dto.BrandResponseDTO;

import java.util.List;
import java.util.UUID;

public interface BrandService {
    BrandResponseDTO createBrand(BrandRequestDTO brandRequestDTO);
    List<BrandResponseDTO> getBrands();
    BrandResponseDTO findBrandById(UUID id);
    BrandResponseDTO updateBrand(UUID id, BrandRequestDTO brandRequestDTO);
    void deleteBrand(UUID id);

}
