package com.example.btth5426.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "Device")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Getter
@Setter
@Builder
public class Device {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int deviceId;
    private String deviceName;
    private String modelCode;
    private double price;
    private LocalDate manuFactureDate;
    private String deviceImage;
    private boolean available;

    @ManyToOne
    @JoinColumn(name = "brandId")
    private Brand brand;
}
