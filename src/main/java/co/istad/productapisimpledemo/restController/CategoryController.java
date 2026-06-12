package co.istad.productapisimpledemo.restController;

import co.istad.productapisimpledemo.dto.CategoryRequest;
import co.istad.productapisimpledemo.dto.CategoryResponse;
import co.istad.productapisimpledemo.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

//    @GetMapping
//    public List<CategoryResponse> getAllCategory() {
//        return categoryService.getAll();
//    }

    @GetMapping
    public Page<CategoryResponse> getAllCategory(Pageable pageable) {
        return categoryService.getAllCategory(pageable);
    }

    @GetMapping("/{id}")
    public CategoryResponse getCategoryById(@PathVariable Integer id) {
        return categoryService.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CategoryResponse createCategory(@Valid @RequestBody CategoryRequest categoryRequest) {
        return categoryService.createCategory(categoryRequest);
    }

    @PatchMapping("/{id}")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public CategoryResponse updateCategory(
            @PathVariable Integer id,
            @RequestBody CategoryRequest categoryRequest
    ) {
        return categoryService.updateById(id, categoryRequest);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCategory(@PathVariable Integer id) {
        categoryService.deleteById(id);
    }

//    ----------
    @GetMapping("/{name}")
    public Boolean getCategoryByName(@PathVariable String name) {
        return categoryService.findByName(name);
    }

    @GetMapping("/search")
    public Page<CategoryResponse> searchByName(@RequestParam String name, Pageable pageable) {
        return categoryService.searchByName(name, pageable);
    }

    @PatchMapping("/soft-delete/{id}")
    public CategoryResponse softDeleteById(@PathVariable Integer id) {
        return categoryService.softDeleteById(id);
    }
}
