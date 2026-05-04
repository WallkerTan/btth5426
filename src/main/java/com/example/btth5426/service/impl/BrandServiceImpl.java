package com.example.btth5426.service.impl;

import com.example.btth5426.dto.BrandDTO;
import com.example.btth5426.model.Brand;
import com.example.btth5426.repository.IBrandRepository;
import com.example.btth5426.repository.IDeviceRepository;
import com.example.btth5426.service.IBrandService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class BrandServiceImpl implements IBrandService {

    private final IBrandRepository repository;
    private final IDeviceRepository deviceRepository;
    @Override
    public List<Brand> findByNameThisPage(String name, Integer page, Integer size) {

        if (name == null) name = "";

        Pageable pageable = PageRequest.of(page, size);

        Page<Brand> result = repository.findByNameContaining(name, pageable);

        return result.getContent();
    }

    @Override
    public Brand add(BrandDTO brandDTO) {

        if (existsByName(brandDTO.getName())) {
            throw new RuntimeException("Brand đã tồn tại!");
        }

        return repository.save(toBrand(brandDTO));
    }

    @Override
    public Brand update(BrandDTO brandDTO) {

        Brand brand = repository.findById(brandDTO.getBrandId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy Brand"));

        brand.setName(brandDTO.getName());
        brand.setDescription(brandDTO.getDescription());

        return repository.save(brand);
    }

    @Override
    public Brand delete(Integer id) {

        Brand brand = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy Brand"));

        deviceRepository.deleteByBrand(brand);
        repository.delete(brand);

        return brand;
    }

    @Override
    public Brand deleteByName(String name) {

        Brand brand = repository.findByName(name)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy Brand"));

        repository.delete(brand);

        return brand;
    }

    @Override
    public boolean existsByName(String name) {
        return repository.existsByName(name);
    }

    private Brand toBrand(BrandDTO dto) {
        return Brand.builder()
                .brandId(dto.getBrandId())
                .name(dto.getName())
                .description(dto.getDescription())
                .build();
    }
}