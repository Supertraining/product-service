package ar.edu.utn.diplomatura.productservice.repository;

import ar.edu.utn.diplomatura.productservice.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByCustomerId(Long customerId);
}
