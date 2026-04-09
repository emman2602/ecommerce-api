package com.aledul.ecommerce_api.service;

import com.aledul.ecommerce_api.dto.ProductRequestDTO;
import com.aledul.ecommerce_api.dto.ProductResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;


import java.io.IOException;
import java.util.List;
import java.util.UUID;

public interface ProductService {
    ProductResponseDTO createProduct(ProductRequestDTO requestDTO);
    Page<ProductResponseDTO> getProducts(Pageable pageable);
    ProductResponseDTO findProductById(UUID id);
    ProductResponseDTO findProductBySku(String sku);
    ProductResponseDTO updateProduct(UUID id, ProductRequestDTO requestDTO);
    ProductResponseDTO uploadImage(UUID id, MultipartFile file) throws IOException;
    void deleteProduct(UUID id);
}
