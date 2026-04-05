package com.aledul.ecommerce_api.service.impl;

import com.aledul.ecommerce_api.dto.ProductRequestDTO;
import com.aledul.ecommerce_api.dto.ProductResponseDTO;
import com.aledul.ecommerce_api.entity.Brand;
import com.aledul.ecommerce_api.entity.Category;
import com.aledul.ecommerce_api.entity.Product;
import com.aledul.ecommerce_api.repository.BrandRepository;
import com.aledul.ecommerce_api.repository.CategoryRepository;
import com.aledul.ecommerce_api.repository.ProductRepository;
import com.aledul.ecommerce_api.service.ProductService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final BrandRepository brandRepository;

    public ProductServiceImpl(ProductRepository productRepository, CategoryRepository categoryRepository, BrandRepository brandRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
        this.brandRepository = brandRepository;
    }

    @Override
    public ProductResponseDTO createProduct(ProductRequestDTO requestDTO) {
        Optional<Product> existingProduct = productRepository.findBySku(requestDTO.sku());
        if (existingProduct.isPresent()){
           throw new IllegalArgumentException("El SKU ya existe");
        }

        Category category = categoryRepository.findById(requestDTO.categoryId())
                .orElseThrow(()-> new IllegalArgumentException("La categoria no existe"));
        Brand brand = brandRepository.findById(requestDTO.brandId())
                .orElseThrow(()-> new IllegalArgumentException("La marca no existe"));
        Product product = new Product();
        product.setSku(requestDTO.sku());
        product.setName(requestDTO.name());
        product.setDescription(requestDTO.description());
        product.setPrice(requestDTO.price());
        product.setStock(requestDTO.stock());
        product.setCategory(category);
        product.setBrand(brand);

        Product savedProduct = productRepository.save(product);
        return toResponseDTO(savedProduct);

    }

    @Override
    public Page<ProductResponseDTO> getProducts(Pageable pageable) {
        Page<Product> productPage = productRepository.findAll(pageable);
        return productPage.map(this::toResponseDTO);
    }

    @Override
    public ProductResponseDTO findProductById(UUID id) {
        return productRepository.findById(id)
                .map(this::toResponseDTO)
                .orElseThrow(()-> new IllegalArgumentException("El producto no existe"));
    }

    @Override
    public ProductResponseDTO findProductBySku(String sku) {
        return productRepository.findBySku(sku)
                .map(this::toResponseDTO)
                .orElseThrow(() -> new RuntimeException("El producto con SKU '" + sku + "' no existe"));
    }

    @Override
    public ProductResponseDTO updateProduct(UUID id, ProductRequestDTO requestDTO) {
        Product product = productRepository.findById(id)
                .orElseThrow(()-> new IllegalArgumentException("El producto no existe"));
        Category category = categoryRepository.findById(requestDTO.categoryId())
                .orElseThrow(()-> new IllegalArgumentException("No existe la categoria"));
        Brand brand = brandRepository.findById(requestDTO.brandId())
                .orElseThrow(()-> new IllegalArgumentException("No existe la marca"));

        product.setSku(requestDTO.sku());
        product.setName(requestDTO.name());
        product.setDescription(requestDTO.description());
        product.setPrice(requestDTO.price());
        product.setStock(requestDTO.stock());
        product.setBrand(brand);
        product.setCategory(category);

        return toResponseDTO(productRepository.save(product));
    }

    @Override
    public void deleteProduct(UUID id) {
        Product product = productRepository.findById(id)
                .orElseThrow(()-> new IllegalArgumentException("El producto no existe"));
        product.setIsActive(false);
        productRepository.save(product);
    }


    private ProductResponseDTO toResponseDTO(Product product){
        return new ProductResponseDTO(
                product.getId(),
                product.getSku(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                product.getStock(),
                product.getBrand().getName(),
                product.getCategory().getName(),
                product.getIsActive()
        );
    }
}
