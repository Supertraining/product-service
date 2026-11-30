package ar.edu.utn.diplomatura.productservice.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record ProductRequestDTO(
        @Schema(example = "Caja de ahorro") @NotBlank @Size(max = 100) String name,
        @Schema(example = "1") @NotNull @Positive Long customerId
) {
}
