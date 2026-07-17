package co.istad.productapisimpledemo.service;

import co.istad.productapisimpledemo.dto.CategoryRequest;
import co.istad.productapisimpledemo.dto.CategoryResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface CategoryService {
    CategoryResponse createCategory(CategoryRequest request);
    List<CategoryResponse> getAll();

    Page<CategoryResponse> getAllCategory(Pageable pageable);
    Page<CategoryResponse> searchByName(String name, Pageable pageable);

    CategoryResponse getById(Integer id);
    CategoryResponse updateById(Integer id, CategoryRequest request);
    void deleteById(Integer id);
    Boolean findByName(String name);

    CategoryResponse softDeleteById(Integer id);

    Page<CategoryResponse> findParentCategories(String sortDirection, Pageable pageable);
}
