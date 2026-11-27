package ar.edu.utn.diplomatura.productservice.service;

import ar.edu.utn.diplomatura.productservice.dto.ProductRequestDTO;
import ar.edu.utn.diplomatura.productservice.dto.ProductResponseDTO;
import ar.edu.utn.diplomatura.productservice.entity.Product;
import ar.edu.utn.diplomatura.productservice.mapper.ProductMapper;
import ar.edu.utn.diplomatura.productservice.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class ProductServiceTest {

    private final ProductRepository repository = mock(ProductRepository.class);
    private final ProductService service = new ProductService(repository, new ProductMapper());

    @Test
    void returnsGeneratedIdWithSubmittedFields() {
        when(repository.save(any(Product.class))).thenAnswer(call -> {
            Product product = call.getArgument(0);
            ReflectionTestUtils.setField(product, "id", 17L);
            return product;
        });

        assertThat(service.create(new ProductRequestDTO("Tarjeta", 3L)))
                .isEqualTo(new ProductResponseDTO(17L, "Tarjeta", 3L));
    }

    @Test
    void returnsAnEmptyListWhenTheCustomerHasNoProducts() {
        when(repository.findByCustomerId(3L)).thenReturn(List.of());

        assertThat(service.findByCustomerId(3L)).isEmpty();
    }
}
