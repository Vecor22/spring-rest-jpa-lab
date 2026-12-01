package com.laboratoriofirst.springrestjpalab.category.dto;

public record CategoryResponse(
        Long id,
        String name,
        String description
) {
}
