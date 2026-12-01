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
        if (categoryRepository.existsByNameIgnoreCase(request.name())) {
            throw new DuplicateCategoryNameException(request.name());
        }

        Category category = categoryMapper.toEntity(request);
        Category savedCategoy = categoryRepository.save(category);
        return categoryMapper.toResponse(savedCategoy);
    }

    public List<CategoryResponse> findAll() {
        return categoryRepository.findAll().stream()
                .map(category -> categoryMapper.toResponse(category))
                .toList();
    }

    public CategoryResponse findById(Long id) {
        return categoryMapper.toResponse(requiredCategory(id));
    }

    @Transactional
    public CategoryResponse update(CategoryRequest request) {
        if (categoryRepository.existsByNameIgnoreCaseAndIdNot(request.name())) {
            throw new DuplicateCategoryNameException(request.name());
        }

        Category category = categoryMapper.toEntity(request);
        Category savedCategory = categoryRepository.save(category);
        return categoryMapper.toResponse(savedCategory);
    }

    @Transactional
    public void delete(Long id) {
        Category category = requiredCategory(id);
        categoryRepository.delete(category);
    }

    // -------------------------------------------------------------------

    private Category requiredCategory(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException(id));
    }



}
