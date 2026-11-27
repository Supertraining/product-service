package ar.edu.utn.diplomatura.productservice.repository;

import ar.edu.utn.diplomatura.productservice.entity.Product;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class ProductRepositoryTest {

    @Autowired
    private ProductRepository repository;

    @Test
    void onlyReturnsProductsOfTheRequestedCustomer() {
        repository.saveAndFlush(new Product("Caja de ahorro", 1L));
        repository.saveAndFlush(new Product("Tarjeta", 2L));

        assertThat(repository.findByCustomerId(1L)).extracting(Product::getName).containsExactly("Caja de ahorro");
        assertThat(repository.findByCustomerId(3L)).isEmpty();
    }
}
