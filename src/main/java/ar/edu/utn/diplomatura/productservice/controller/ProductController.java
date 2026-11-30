package ar.edu.utn.diplomatura.productservice.controller;

import ar.edu.utn.diplomatura.productservice.dto.ProductRequestDTO;
import ar.edu.utn.diplomatura.productservice.dto.ProductResponseDTO;
import ar.edu.utn.diplomatura.productservice.exception.ErrorResponse;
import ar.edu.utn.diplomatura.productservice.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/products")
@Tag(name = "Productos")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Crear producto para un cliente")
    @ApiResponse(responseCode = "201", description = "Producto creado", useReturnTypeSchema = true)
    @ApiResponse(responseCode = "400", description = "Datos del producto inválidos",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    public ProductResponseDTO create(@Valid @RequestBody ProductRequestDTO request) {
        return service.create(request);
    }

    @GetMapping("/customer/{customerId}")
    @Operation(summary = "Listar productos por ID de cliente",
            description = "Devuelve una lista vacía si el ID no tiene productos asociados.")
    @ApiResponse(responseCode = "200", description = "Lista de productos", useReturnTypeSchema = true)
    @ApiResponse(responseCode = "400", description = "ID inválido",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    public List<ProductResponseDTO> findByCustomerId(@PathVariable @Positive Long customerId) {
        return service.findByCustomerId(customerId);
    }
}
