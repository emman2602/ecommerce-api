package com.aledul.ecommerce_api.service.impl;

import com.aledul.ecommerce_api.dto.BrandRequestDTO;
import com.aledul.ecommerce_api.dto.BrandResponseDTO;
import com.aledul.ecommerce_api.entity.Brand;
import com.aledul.ecommerce_api.repository.BrandRepository;
import com.aledul.ecommerce_api.service.BrandService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class BrandServiceImpl implements BrandService {
    private  final BrandRepository brandRepository;

    public BrandServiceImpl(BrandRepository brandRepository) {
        this.brandRepository = brandRepository;
    }

    @Override
    public BrandResponseDTO createBrand(BrandRequestDTO brandRequestDTO) {
        brandRepository.findByName(brandRequestDTO.name())
                .ifPresent(brand ->
                {throw  new IllegalArgumentException("La marca ya existe");
                });

        Brand brand = new Brand();
        brand.setName(brandRequestDTO.name());
        Brand savedBrand = brandRepository.save(brand);
        return toResponseDTO(savedBrand);
    }

    @Override
    public List<BrandResponseDTO> getBrands() {
        return brandRepository.findAll().stream()
                .map(this::toResponseDTO)
                .toList();
    }

    @Override
    public BrandResponseDTO findBrandById(UUID id) {
        return brandRepository.findById(id)
                .map(this::toResponseDTO)
                .orElseThrow(() -> new RuntimeException("La marca con id: " +id+ " No existe"));
    }

    @Override
    public BrandResponseDTO updateBrand(UUID id, BrandRequestDTO brandRequestDTO) {
        Brand brand = brandRepository.findById(id)
                .orElseThrow(()-> new IllegalArgumentException("La marca no existe"));
        brand.setName(brandRequestDTO.name());
        return toResponseDTO(brandRepository.save(brand));
    }

    @Override
    public void deleteBrand(UUID id) {
        Brand brand = brandRepository.findById(id)
                .orElseThrow(()-> new IllegalArgumentException("La marca no existe"));
        brand.setIsActive(false);
        brandRepository.save(brand);
    }

    private BrandResponseDTO toResponseDTO(Brand brand){
        return new BrandResponseDTO(
                brand.getId(),
                brand.getName(),
                brand.getIsActive()
        );
    }
}
