package com.aledul.ecommerce_api.repository;

import com.aledul.ecommerce_api.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface CategoryRepository  extends JpaRepository<Category, UUID> {
    Optional<Category> findByName(String name);
}
