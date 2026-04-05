package com.aledul.ecommerce_api.dto;

import jakarta.validation.constraints.NotBlank;

public record AddressRequestDTO(
        @NotBlank(message = "La calle es obligatoria") String street,
        @NotBlank(message = "El número exterior es obligatorio") String externalNumber,
        String internalNumber,
        @NotBlank(message = "El código postal es obligatorio") String zipCode,
        @NotBlank(message = "El estado es obligatorio") String state,
        @NotBlank(message = "La ciudad es obligatoria") String city,
        @NotBlank(message = "El país es obligatorio") String country,
        @NotBlank(message = "La colonia/barrio es obligatoria") String neighborhood,
        @NotBlank(message = "El tipo de dirección es obligatorio (Ej: Casa, Oficina)") String typeOfAddress,
        @NotBlank(message = "Las referencias son obligatorias para el repartidor") String references
) {
}
