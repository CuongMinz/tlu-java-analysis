package com.seafood.buffet_management.repository;

import com.seafood.buffet_management.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
// Đã chuyển đổi từ class thành interface và sửa đường dẫn package chuẩn của bạn
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Hàm tìm kiếm sản phẩm theo tên hoặc loại (không phân biệt chữ hoa/thường)
    List<Product> findByNameContainingIgnoreCaseOrTypeContainingIgnoreCase(
            String name,
            String type
    );
}


