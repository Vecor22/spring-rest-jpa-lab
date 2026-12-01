package com.laboratoriofirst.springrestjpalab.category.exception;

import com.laboratoriofirst.springrestjpalab.shared.exception.ResourceNotFoundException;

public class CategoryNotFoundException extends ResourceNotFoundException {

    public CategoryNotFoundException(Long id) {
        super("No se encontró la categoría con ID " + id);
    }
}
