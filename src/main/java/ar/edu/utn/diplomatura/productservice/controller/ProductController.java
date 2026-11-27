package ar.edu.utn.diplomatura.productservice.controller;

import ar.edu.utn.diplomatura.productservice.dto.ProductRequestDTO;
import ar.edu.utn.diplomatura.productservice.dto.ProductResponseDTO;
import ar.edu.utn.diplomatura.productservice.service.ProductService;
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
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponseDTO create(@Valid @RequestBody ProductRequestDTO request) {
        return service.create(request);
    }

    @GetMapping("/customer/{customerId}")
    public List<ProductResponseDTO> findByCustomerId(@PathVariable @Positive Long customerId) {
        return service.findByCustomerId(customerId);
    }
}
