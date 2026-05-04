package com.example.btth5426.repository;

import com.example.btth5426.model.Brand;
import com.example.btth5426.model.Device;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IDeviceRepository extends JpaRepository<Device, Integer> {

    // tìm theo tên + phân trang
    Page<Device> findByDeviceNameContaining(String name, Pageable pageable);
    //tìm theo id_brand phân trang
    Page<Device> findByBrand_BrandId(Integer brandId, Pageable pageable);

    void deleteByBrand(Brand brand);

}