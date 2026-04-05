package com.aledul.ecommerce_api.service;

import com.aledul.ecommerce_api.dto.CategoryRequestDTO;
import com.aledul.ecommerce_api.dto.CategoryResponseDTO;

import java.util.List;
import java.util.UUID;

public interface CategoryService {
    CategoryResponseDTO createCategory(CategoryRequestDTO categoryRequestDTO);
    List<CategoryResponseDTO> getCategories();
    CategoryResponseDTO findCategoryById(UUID id);
    CategoryResponseDTO updateCategory(UUID id, CategoryRequestDTO categoryRequestDTO);
    void deleteCategory(UUID id);
}
