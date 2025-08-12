package com.example.asset_service.entity;



import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "assets")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Asset {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "asset_id", unique = true, nullable = false)
    private String assetId;

    @Column(nullable = false)
    private String name;

    private Long assetTypeId; // Reference to AssetType (no FK constraint)

    private Long manufacturerId;  // Just storing ID (assume managed by a different microservice)

    private Long locationId;

    private LocalDate purchaseDate;

    private String status; // e.g., Allocated, Unallocated, In Maintenance
}

