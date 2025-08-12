package com.example.asset_service.service;



import com.example.asset_service.entity.Asset;

import java.util.List;

public interface AssetService {
    Asset saveAsset(Asset asset);
    List<Asset> getAllAssets();
    Asset getAssetByAssetId(String assetId);
    List<Asset> getAssetsByLocationId(Long locationId);
}
