package co.istad.productapisimpledemo.repository;

import co.istad.productapisimpledemo.dto.CategoryResponse;
import co.istad.productapisimpledemo.entity.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Integer> {
    Boolean existsByName(String name);

    Page<CategoryResponse> searchByNameContainingIgnoreCase(String name, Pageable pageable);

    Page<CategoryResponse> findByParentCategoryIsNull(Pageable pageable);
}
