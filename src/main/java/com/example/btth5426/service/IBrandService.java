package com.example.btth5426.service;

import com.example.btth5426.dto.BrandDTO;
import com.example.btth5426.model.Brand;

import java.util.List;

public interface IBrandService {

    List<Brand> findByNameThisPage(String name, Integer page, Integer size);

    Brand add(BrandDTO brandDTO);

    Brand update(BrandDTO brandDTO);

    Brand delete(Integer id);

    Brand deleteByName(String name);

    boolean existsByName(String name);
}