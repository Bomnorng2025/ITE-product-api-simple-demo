package co.istad.productapisimpledemo.service;

import co.istad.productapisimpledemo.dto.ProductRequest;
import co.istad.productapisimpledemo.dto.ProductResponse;
import co.istad.productapisimpledemo.dto.UpdateProductRequest;
import co.istad.productapisimpledemo.entity.Category;
import co.istad.productapisimpledemo.entity.Product;
import co.istad.productapisimpledemo.mapper.ProductMapper;
import co.istad.productapisimpledemo.repository.CategoryRepository;
import co.istad.productapisimpledemo.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final ProductMapper productMapper;
    private final CategoryRepository categoryRepository;

//    private final ProductRepositoryOld productRepository = new ProductRepositoryOld();

//    private Integer nextProductId = productRepository.getProductList().stream()
//            .mapToInt(Product::getId)
//            .max()
//            .orElse(0) + 1;

//    private Integer nextProductId = 1004;

//    map to entity
//    private Product mapToEntity(ProductRequest request) {
//        Product product = new Product();
//        product.setName(request.name());
//        product.setDescription(request.description());
//        product.setPrice(request.price());
//
//        return product;
//    }

//    map to response
//    private  ProductResponse mapToResponse(Product product) {
//        return new ProductResponse(
//                product.getId(),
//                product.getName(),
//                product.getDescription(),
//                product.getPrice()
//        );
//    }

    @Override
    public ProductResponse createProduct(ProductRequest product) {
//        return mapToResponse(productRepository.createProduct(
//                new Product(
//                        nextProductId++,
//                        product.name(),
//                        product.description(),
//                        product.price(),
//                        new Random().nextInt(1, 1001)
//                )
//        ));

        Category category = categoryRepository.findById(product.categoryId())
                .orElseThrow(() -> new NoSuchElementException("Category with id = " + product.categoryId() + " not found..!"));

        var pro = productMapper.mapToEntity(product);
        pro.setUser_id(1);
        pro.setCategory(category);

        return productMapper.mapToResponse(productRepository.save(pro));

    }

    @Override
    public List<ProductResponse> findAllProducts() {
//        return productRepository.getProductList().stream()
//        return productRepository.getProductList().stream()
        return productRepository.findAll().stream()
                .map(productMapper::mapToResponse)
                .toList();
    }

    @Override
    public ProductResponse getProductById(Integer id) {
//        Product product = productRepository.findProductById(id);
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Product not found"));
//        if (product == null) {
//            log.info("-> Product with id {} not found..!", id);
//            return null;
//        }
        return productMapper.mapToResponse(product);
    }

    @Override
    public ProductResponse updateProduct(Integer id, UpdateProductRequest product) {

//        var existingProduct = productRepository.findProductById(id);
        var existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Product not found!"));
//        if (existingProduct == null) {
//            log.info("-> Product not found..!");
//        }

        if (product.name() != null)
            existingProduct.setName(product.name());
        if (product.description() != null)
            existingProduct.setDescription(product.description());
        if (product.price() != null)
            existingProduct.setPrice(product.price());

//        productRepository.updateProduct(existingProduct);
        productRepository.save(existingProduct);
        return productMapper.mapToResponse(existingProduct);
    }

    @Override
    public boolean deleteProduct(Integer id) {
//        var existingProduct = productRepository.findProductById(id);
        var existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Product with id = " + id + " not found!"));
        if (existingProduct == null) {
            return false;
        }
//        productRepository.deleteProductById(id);
        productRepository.delete(existingProduct);
        return true;
    }

    @Override
    public Page<ProductResponse> searchByName(String keyword, Pageable pageable) {
        return productRepository.searchByNameContainingIgnoreCase(keyword, pageable);
    }

    @Override
    public Page<ProductResponse> findAllProducts(Pageable pageable) {
        return productRepository.findAll(pageable)
                .map(productMapper::mapToResponse);
    }
}
