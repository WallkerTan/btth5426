package com.example.btth5426.repository;

import com.example.btth5426.model.Brand;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IBrandRepository extends JpaRepository<Brand, Integer> {

    // tìm theo tên + phân trang
    Page<Brand> findByNameContaining(String name, Pageable pageable);

    // tìm chính xác theo tên
    Optional<Brand> findByName(String name);

    // xóa theo tên
    void deleteByName(String name);

    // check tồn tại
    boolean existsByName(String name);
}