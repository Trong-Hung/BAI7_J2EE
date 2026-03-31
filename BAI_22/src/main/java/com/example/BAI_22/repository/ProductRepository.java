package com.example.BAI_22.repository;

import com.example.BAI_22.model.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {
    // Truy vấn để Tìm kiếm tên + Lọc danh mục + Phân trang
    @Query("SELECT p FROM Product p WHERE p.name LIKE %:keyword% AND (:categoryId = 0 OR p.category.id = :categoryId)")
    Page<Product> searchAndFilter(@Param("keyword") String keyword, @Param("categoryId") int categoryId, Pageable pageable);
}