package com.example.BAI_22.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity // Đánh dấu đây là một bảng trong CSDL
public class Category {

    @Id // Đánh dấu đây là Khóa chính (Primary Key)
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Tự động tăng ID
    private int id;

    @NotBlank(message = "Tên danh mục không được để trống")
    private String name;

    // 1. Constructor mặc định (Bắt buộc của JPA)
    public Category() {
    }

    // 2. Constructor đầy đủ tham số
    public Category(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // 3. Getter & Setter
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