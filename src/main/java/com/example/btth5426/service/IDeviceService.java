package com.example.btth5426.service;

import com.example.btth5426.dto.DeviceDTO;
import com.example.btth5426.model.Brand;
import com.example.btth5426.model.Device;
import org.springframework.data.domain.Page;

import java.util.List;

public interface IDeviceService {

    List<Device> findByNameThisPage(String name, Integer page, Integer size);

    Page<Device> findByBrandId(Integer brandId, Integer page, Integer size);

    Device add(DeviceDTO dto);
    Device update(DeviceDTO dto);
    Device delete(Integer id);
}