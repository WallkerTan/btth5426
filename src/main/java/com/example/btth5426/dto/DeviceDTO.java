package com.example.btth5426.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DeviceDTO {

    private int deviceId;

    @NotBlank(message = "Tên thiết bị không được để trống")
    private String deviceName;

    @NotBlank(message = "Model không được để trống")
    private String modelCode;

    @Positive(message = "Giá phải lớn hơn 0")
    private double price;

    @NotNull(message = "Ngày sản xuất không được để trống")
    private LocalDate manuFactureDate;

    private String deviceImage;

    private boolean available;

    @Min(value = 1, message = "Phải chọn brand")
    private int brandId;
}