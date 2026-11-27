package ar.edu.utn.diplomatura.productservice.mapper;

import ar.edu.utn.diplomatura.productservice.dto.ProductRequestDTO;
import ar.edu.utn.diplomatura.productservice.dto.ProductResponseDTO;
import ar.edu.utn.diplomatura.productservice.entity.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public Product toEntity(ProductRequestDTO request) {
        return new Product(request.name(), request.customerId());
    }

    public ProductResponseDTO toResponse(Product product) {
        return new ProductResponseDTO(product.getId(), product.getName(), product.getCustomerId());
    }
}
