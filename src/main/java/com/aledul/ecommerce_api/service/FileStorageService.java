package com.aledul.ecommerce_api.service;

import com.aledul.ecommerce_api.dto.ProductResponseDTO;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface FileStorageService {
    String uploadImage(MultipartFile file) throws IOException;
}
