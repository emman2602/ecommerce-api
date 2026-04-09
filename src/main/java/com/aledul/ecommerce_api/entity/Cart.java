package com.aledul.ecommerce_api.entity;

import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.redis.core.RedisHash;
import org.springframework.data.redis.core.TimeToLive;

import java.util.ArrayList;
import java.util.List;

@RedisHash("Cart")
@Getter
@Setter
public class Cart {

    @Id
    private String id;
    private List<CartItem> items = new ArrayList<>();
    @TimeToLive
    private Long expirationInSeconds = 86400L;
}
