package co.istad.productapisimpledemo.repository;

import co.istad.productapisimpledemo.entity.Category;
import co.istad.productapisimpledemo.entity.Product;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

@Repository
public class ProductRepositoryOld {
    private List<Product> productList = new ArrayList<>() {{
//        add(new Product(1001, "Cocacola", "Nice when cool", 25.0f, 1, new Category()));
//        add(new Product(1002, "Coca", "Nice when cool", 20.0f, 2, new Category()));
//        add(new Product(1003, "Milk", "Nice when cool", 20.0f, 2, new Category()));
    }};

    public List<Product> getProductList() {
        return productList;
    }

    public Product createProduct(Product product) {
        productList.add(product);
        return product;
    }

    public Product findProductById(Integer id) {
        return productList.stream()
                .filter(product -> product.getId() == id)
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("Product not found..!"));
    }

    public Product updateProduct(Product updateProduct) {
        for (int i = 0; i < productList.size(); i++) {
            var product = productList.get(i);
            if (product.getId() == i) {
                productList.set(i, updateProduct);
                return updateProduct;
            }
        }
        return null;
    }
//    var keyword is the type that like the right return value

    public boolean deleteProductById(Integer id) {
        return productList.removeIf(product -> product.getId() == id);
    }
}
