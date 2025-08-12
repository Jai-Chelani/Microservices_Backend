package com.example.asset_service.repository;


import com.example.asset_service.entity.Asset;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AssetRepository extends JpaRepository<Asset, Long> {
    Asset findByAssetId(String assetId);
    List<Asset> findByLocationId(Long locationId);
}