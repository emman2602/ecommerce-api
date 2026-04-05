package com.aledul.ecommerce_api.service.impl;

import com.aledul.ecommerce_api.dto.CategoryRequestDTO;
import com.aledul.ecommerce_api.dto.CategoryResponseDTO;
import com.aledul.ecommerce_api.entity.Category;
import com.aledul.ecommerce_api.repository.CategoryRepository;
import com.aledul.ecommerce_api.service.CategoryService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public CategoryResponseDTO createCategory(CategoryRequestDTO categoryRequestDTO) {
        categoryRepository.findByName(categoryRequestDTO.name())
                .ifPresent(c -> {
                    throw new IllegalArgumentException("La categoria ya existe");
                });

        Category category = new Category();
        category.setName(categoryRequestDTO.name());
        category.setDescription(categoryRequestDTO.description());

        Category savedCategory = categoryRepository.save(category);
        return toResponseDTO(savedCategory);
    }

    @Override
    public List<CategoryResponseDTO> getCategories() {
        return categoryRepository.findAll()
                .stream()
                .map(this::toResponseDTO)
                .toList();
    }

    @Override
    public CategoryResponseDTO findCategoryById(UUID id) {
        return categoryRepository.findById(id)
                .map(this::toResponseDTO)
                .orElseThrow(() -> new RuntimeException("La categoria con id: " +id+ " No existe"));
    }

    @Override
    public CategoryResponseDTO updateCategory(UUID id, CategoryRequestDTO categoryRequestDTO) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(()-> new IllegalArgumentException("La categoria no existe"));

        category.setName(categoryRequestDTO.name());
        category.setDescription(categoryRequestDTO.description());
        return toResponseDTO(categoryRepository.save(category));
    }

    @Override
    public void deleteCategory(UUID id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(()-> new IllegalArgumentException("La categoria no existe"));
        category.setIsActive(false);
        categoryRepository.save(category);
    }

    private CategoryResponseDTO toResponseDTO(Category category){
        return new CategoryResponseDTO(
                category.getId(),
                category.getName(),
                category.getDescription(),
                category.getIsActive()
        );
    }
}
