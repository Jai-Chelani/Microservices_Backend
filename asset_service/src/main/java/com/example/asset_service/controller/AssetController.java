package com.example.asset_service.controller;


import com.example.asset_service.entity.Asset;
import com.example.asset_service.service.AssetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/assets")
public class AssetController {

    @Autowired
    private AssetService assetService;

    @PostMapping
    public Asset createAsset(@RequestBody Asset asset) {
        return assetService.saveAsset(asset);
    }

    @GetMapping
    public List<Asset> getAllAssets() {
        return assetService.getAllAssets();
    }

    @GetMapping("/{assetId}")
    public Asset getAssetByAssetId(@PathVariable String assetId) {
        return assetService.getAssetByAssetId(assetId);
    }

    @GetMapping("/location/{locationId}")
    public List<Asset> getAssetsByLocation(@PathVariable Long locationId) {
        return assetService.getAssetsByLocationId(locationId);
    }
}
