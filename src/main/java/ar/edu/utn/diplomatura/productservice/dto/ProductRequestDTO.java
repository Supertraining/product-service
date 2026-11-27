package ar.edu.utn.diplomatura.productservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record ProductRequestDTO(
        @NotBlank @Size(max = 100) String name,
        @NotNull @Positive Long customerId
) {
}
