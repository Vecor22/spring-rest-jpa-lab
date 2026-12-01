package com.laboratoriofirst.springrestjpalab.category;

import com.laboratoriofirst.springrestjpalab.category.dto.CategoryRequest;
import com.laboratoriofirst.springrestjpalab.category.dto.CategoryResponse;
import com.laboratoriofirst.springrestjpalab.category.exception.CategoryNotFoundException;
import com.laboratoriofirst.springrestjpalab.category.exception.DuplicateCategoryNameException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    public CategoryService(CategoryRepository categoryRepository, CategoryMapper categoryMapper) {
        this.categoryRepository = categoryRepository;
        this.categoryMapper = categoryMapper;
    }

    @Transactional
    public CategoryResponse create(CategoryRequest request) {

        String name = request.name().trim();

        if (categoryRepository.existsByNameIgnoreCase(name)) {
            throw new DuplicateCategoryNameException(name);
        }

        Category category = new Category(name, request.description());
        Category savedCategory = categoryRepository.save(category);
        return categoryMapper.toResponse(savedCategory);
    }

    public List<CategoryResponse> findAll() {
        return categoryRepository.findAll().stream()
                .map(category -> categoryMapper.toResponse(category))
                .toList();
    }

    public CategoryResponse findById(Long id) {
        return categoryMapper.toResponse(findCategoryOrThrow(id));
    }

    @Transactional
    public CategoryResponse update(Long id, CategoryRequest request) {

        Category category = findCategoryOrThrow(id);
        String name = request.name().trim();

        if (categoryRepository.existsByNameIgnoreCaseAndIdNot(name, id)) {
            throw new DuplicateCategoryNameException(name);
        }

        category.updateCategory(name, request.description());
        Category savedCategory = categoryRepository.save(category);
        return categoryMapper.toResponse(savedCategory);

    }

    @Transactional
    public void delete(Long id) {
        Category category = findCategoryOrThrow(id);
        categoryRepository.delete(category);
    }

    // -------------------------------------------------------------------

    private Category findCategoryOrThrow(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException(id));
    }



}
