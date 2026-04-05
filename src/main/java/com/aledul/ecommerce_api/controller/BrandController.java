package com.aledul.ecommerce_api.controller;

import com.aledul.ecommerce_api.dto.BrandRequestDTO;
import com.aledul.ecommerce_api.dto.BrandResponseDTO;
import com.aledul.ecommerce_api.service.BrandService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/brands")
public class BrandController {
    private final BrandService brandService;

    public BrandController(BrandService brandService) {
        this.brandService = brandService;
    }

    @GetMapping
    public ResponseEntity<List<BrandResponseDTO>> getBrands(){
        List<BrandResponseDTO> brands =  brandService.getBrands();
        return ResponseEntity.ok(brands);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BrandResponseDTO> getBrandById(@PathVariable UUID id){
        BrandResponseDTO brand = brandService.findBrandById(id);
        return ResponseEntity.ok(brand);
    }

    @PostMapping
    public ResponseEntity<BrandResponseDTO> createBrand(@Valid @RequestBody BrandRequestDTO brand){
        BrandResponseDTO response = brandService.createBrand(brand);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.id())
                .toUri();
        return ResponseEntity.created(location).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BrandResponseDTO> updateBrand( @PathVariable UUID id,@Valid @RequestBody BrandRequestDTO brand){
        BrandResponseDTO updatedBrand = brandService.updateBrand(id, brand);
        return ResponseEntity.ok(updatedBrand);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBrand(@PathVariable UUID id){
        brandService.deleteBrand(id);
        return ResponseEntity.noContent().build();
    }

}
