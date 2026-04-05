package com.aledul.ecommerce_api.dto;

import javax.swing.text.StyledEditorKit;
import java.util.UUID;

public record CategoryResponseDTO(
        UUID id,
        String name,
        String description,
        Boolean isActive

) {
}
