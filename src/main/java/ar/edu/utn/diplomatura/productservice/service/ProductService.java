package ar.edu.utn.diplomatura.productservice.service;

import ar.edu.utn.diplomatura.productservice.dto.ProductRequestDTO;
import ar.edu.utn.diplomatura.productservice.dto.ProductResponseDTO;
import ar.edu.utn.diplomatura.productservice.mapper.ProductMapper;
import ar.edu.utn.diplomatura.productservice.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository;
    private final ProductMapper mapper;

    public ProductService(ProductRepository repository, ProductMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public ProductResponseDTO create(ProductRequestDTO request) {
        return mapper.toResponse(repository.save(mapper.toEntity(request)));
    }

    public List<ProductResponseDTO> findByCustomerId(Long customerId) {
        return repository.findByCustomerId(customerId).stream().map(mapper::toResponse).toList();
    }
}
