package com.example.asset_service.entity;



import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "asset_types")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AssetType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false, unique = true)
    private String name;
}
