package co.istad.productapisimpledemo.service;

import co.istad.productapisimpledemo.dto.ProductRequest;
import co.istad.productapisimpledemo.dto.ProductResponse;
import co.istad.productapisimpledemo.dto.UpdateProductRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ProductService {
    ProductResponse createProduct(ProductRequest product);

    List<ProductResponse> findAllProducts();
    Page<ProductResponse> findAllProducts(Pageable pageable);

    ProductResponse updateProduct(Integer id, UpdateProductRequest product);
    ProductResponse getProductById(Integer id);
    boolean deleteProduct(Integer id);

    Page<ProductResponse> searchByName(String keyword, Pageable pageable);

}
