package co.istad.productapisimpledemo.service;

import co.istad.productapisimpledemo.dto.CategoryRequest;
import co.istad.productapisimpledemo.dto.CategoryResponse;
import co.istad.productapisimpledemo.entity.Category;
import co.istad.productapisimpledemo.exception.ResourceAlreadyExistException;
import co.istad.productapisimpledemo.mapper.CategoryMapper;
import co.istad.productapisimpledemo.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    private final CategoryMapper categoryMapper;
    private final CategoryRepository categoryRepository;

    @Override
    public CategoryResponse createCategory(CategoryRequest request) {
        Category category = categoryMapper.toEntity(request);

        if (request.parentCategoryId() != null) {
            var parentCategory = categoryRepository
                    .findById(request.parentCategoryId())
                    .orElseThrow(() -> new NoSuchElementException("Parent category with id = " + request.parentCategoryId() + "doesn't exists..!"));

            category.setParentCategory(parentCategory);
        }

        if(categoryRepository.existsByName(request.name())){
            throw new ResourceAlreadyExistException("Category with name = " + request.name() + " already exists..!");
        }

        category.setIsDeleted(false);

        var newCategory = categoryRepository.save(category);
        return categoryMapper.toResponse(newCategory);
    }

    @Override
    public List<CategoryResponse> getAll() {
        return categoryRepository.findAll().stream()
                .map(categoryMapper::toResponse)
                .toList();
    }

    @Override
    public CategoryResponse getById(Integer id) {
        Category checkCategory = categoryRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Category with id = " + id + " not found..!"));
        return categoryMapper.toResponse(checkCategory);
    }

    @Override
    public CategoryResponse updateById(Integer id, CategoryRequest request) {
        var checkCategory = categoryRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Category with id = " + id + " not found..!"));

        if (request.name() != null)
            checkCategory.setName(request.name());
        if (request.description() != null)
            checkCategory.setDescription(request.description());

        categoryRepository.save(checkCategory);
        return categoryMapper.toResponse(checkCategory);
    }

    @Override
    public void deleteById(Integer id) {
        var checkCategory = categoryRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Category with id = " + id + " not found..!"));

        categoryRepository.delete(checkCategory);
    }

    @Override
    public Boolean findByName(String name) {
        return categoryRepository.existsByName(name);
    }

//    ----------------

    @Override
    public Page<CategoryResponse> getAllCategory(Pageable pageable) {
        return categoryRepository.findAll(pageable)
                .map(categoryMapper::toResponse);
    }

    @Override
    public Page<CategoryResponse> searchByName(String name, Pageable pageable) {
        return categoryRepository.searchByNameContainingIgnoreCase(name, pageable);
    }

    @Override
    public CategoryResponse softDeleteById(Integer id) {
        var checkCategory = categoryRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Category with id = " + id + " not found..!"));

        checkCategory.setIsDeleted(true);
        return categoryMapper.toResponse(categoryRepository.save(checkCategory));
    }

//    find parent category with sorted
    @Override
    public Page<CategoryResponse> findParentCategories(String sortDirection, Pageable pageable) {
        Sort sort = Sort.by(Sort.Direction.ASC, "name");
        if ("desc".equalsIgnoreCase(sortDirection)) {
            sort = sort.descending();
        } else {
            sort = sort.ascending();
        }
        pageable = PageRequest.of(pageable.getPageNumber(), pageable.getPageSize(), sort);

        return categoryRepository.findByParentCategoryIsNull(pageable);
    }
}
