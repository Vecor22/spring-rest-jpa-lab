package com.laboratoriofirst.springrestjpalab.category.exception;

import com.laboratoriofirst.springrestjpalab.shared.exception.BusinessRuleException;

public class DuplicateCategoryNameException extends BusinessRuleException {

    public DuplicateCategoryNameException(String name) {
        super("Ya existe una categoría con el nombre <<" + name + ">>");
    }
}
