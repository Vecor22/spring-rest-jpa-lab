package com.laboratoriofirst.springrestjpalab.category;

import com.laboratoriofirst.springrestjpalab.category.dto.CategoryRequest;
import com.laboratoriofirst.springrestjpalab.category.dto.CategoryResponse;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapper {

    public Category toEntity(CategoryRequest request) {
        return new Category(request.name(),
                            request.description()
        );
    }

    public CategoryResponse toResponse(Category category) {
        return new CategoryResponse(
                category.getId(),
                category.getName(),
                category.getDescription()
        );
    }
}
