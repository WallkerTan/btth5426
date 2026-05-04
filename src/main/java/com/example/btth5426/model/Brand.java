package com.example.btth5426.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Brand")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Getter
@Setter
@Builder
public class Brand {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int brandId;
    private String name;
    private String description;


}
