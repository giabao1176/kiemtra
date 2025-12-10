package com.example.service;

import com.example.dao.CategoryDao_23110101;
import com.example.model.Category_23110101;
import java.util.List;

public class CategoryService_23110101 {
    private CategoryDao_23110101 dao = new CategoryDao_23110101();

    public List<Category_23110101> findAll() {
        return dao.findAll();
    }

    public Category_23110101 findById(Integer id) {
        return dao.findById(id);
    }
}