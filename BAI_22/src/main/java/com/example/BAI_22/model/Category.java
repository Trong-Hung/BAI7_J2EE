package com.example.BAI_22.model;

import jakarta.validation.constraints.NotBlank;

public class Category {
    private int id;

    @NotBlank(message = "Tên danh mục không được để trống")
    private String name;

    // 1. Constructor mặc định (Bắt buộc)
    public Category() {
    }

    // 2. Constructor đầy đủ tham số (Để sửa lỗi "actual and formal argument lists differ")
    public Category(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // 3. Getter & Setter thủ công (Để sửa lỗi "cannot find symbol method getId")
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}