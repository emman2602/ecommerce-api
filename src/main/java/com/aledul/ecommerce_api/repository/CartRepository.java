package com.aledul.ecommerce_api.repository;

import com.aledul.ecommerce_api.entity.Cart;
import org.springframework.data.repository.CrudRepository;

public interface CartRepository extends CrudRepository<Cart, String> {
}
