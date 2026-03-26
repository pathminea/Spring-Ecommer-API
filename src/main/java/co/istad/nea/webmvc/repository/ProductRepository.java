package co.istad.nea.webmvc.repository;

import co.istad.nea.webmvc.domain.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends
        JpaRepository<Product, String> {
}
