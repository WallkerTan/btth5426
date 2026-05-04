package com.example.btth5426.service.impl;

import com.example.btth5426.dto.DeviceDTO;
import com.example.btth5426.model.Brand;
import com.example.btth5426.model.Device;
import com.example.btth5426.repository.IBrandRepository;
import com.example.btth5426.repository.IDeviceRepository;
import com.example.btth5426.service.IDeviceService;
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

public class DeviceServiceImpl implements IDeviceService {

    private final IDeviceRepository deviceRepository;
    private final IBrandRepository brandRepository;

    @Override
    public List<Device> findByNameThisPage(String name, Integer page, Integer size) {

        if (name == null) name = "";

        Pageable pageable = PageRequest.of(page, size);

        Page<Device> result = deviceRepository.findByDeviceNameContaining(name, pageable);

        return result.getContent();
    }
    @Override
    public Page<Device> findByBrandId(Integer brandId, Integer page, Integer size) {

        Pageable pageable = PageRequest.of(page, size);

        return deviceRepository.findByBrand_BrandId(brandId, pageable);
    }

    @Override
    public Device add(DeviceDTO dto) {

        Brand brand = brandRepository.findById(dto.getBrandId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy Brand"));

        Device device = toDevice(dto, brand);

        return deviceRepository.save(device);
    }

    @Override
    public Device update(DeviceDTO dto) {

        Device device = deviceRepository.findById(dto.getDeviceId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy Device"));

        Brand brand = brandRepository.findById(dto.getBrandId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy Brand"));

        device.setDeviceName(dto.getDeviceName());
        device.setModelCode(dto.getModelCode());
        device.setPrice(dto.getPrice());
        device.setManuFactureDate(dto.getManuFactureDate());
        device.setDeviceImage(dto.getDeviceImage());
        device.setAvailable(dto.isAvailable());
        device.setBrand(brand);

        return deviceRepository.save(device);
    }
    @Override
    public Device delete(Integer id) {

        Device device = deviceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy Device"));

        deviceRepository.delete(device);

        return device;
    }

    private Device toDevice(DeviceDTO dto, Brand brand) {
        return Device.builder()
                .deviceId(dto.getDeviceId())
                .deviceName(dto.getDeviceName())
                .modelCode(dto.getModelCode())
                .price(dto.getPrice())
                .manuFactureDate(dto.getManuFactureDate())
                .deviceImage(dto.getDeviceImage())
                .available(dto.isAvailable())
                .brand(brand)
                .build();
    }
}