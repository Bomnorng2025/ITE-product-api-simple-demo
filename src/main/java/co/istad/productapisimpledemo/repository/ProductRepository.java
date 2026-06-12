package co.istad.productapisimpledemo.repository;

import co.istad.productapisimpledemo.dto.ProductResponse;
import co.istad.productapisimpledemo.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {
    Page<ProductResponse> searchByNameContainingIgnoreCase(String name, Pageable pageable);
}
