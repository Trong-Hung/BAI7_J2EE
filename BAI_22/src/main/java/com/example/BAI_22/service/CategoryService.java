package com.example.BAI_22.service;

import com.example.BAI_22.model.Category;
import com.example.BAI_22.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {
    @Autowired
    private CategoryRepository categoryRepository;

    public List<Category> getAll() {
        return categoryRepository.findAll();
    }

    // Nếu bạn muốn tạo hàm thêm danh mục
    public void add(Category category) {
        categoryRepository.save(category);
    }
}