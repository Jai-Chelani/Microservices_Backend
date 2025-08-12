package com.example.asset_service.service;


import com.example.asset_service.entity.Asset;
import com.example.asset_service.repository.AssetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AssetServiceImpl implements AssetService {

    @Autowired
    private AssetRepository assetRepository;

    @Override
    public Asset saveAsset(Asset asset) {
        return assetRepository.save(asset);
    }

    @Override
    public List<Asset> getAllAssets() {
        return assetRepository.findAll();
    }

    @Override
    public Asset getAssetByAssetId(String assetId) {
        return assetRepository.findByAssetId(assetId);
    }

    @Override
    public List<Asset> getAssetsByLocationId(Long locationId) {
        return assetRepository.findByLocationId(locationId);
    }
}