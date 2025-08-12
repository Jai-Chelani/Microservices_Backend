package com.example.asset_service.controller;


import com.example.asset_service.entity.AssetType;
import com.example.asset_service.service.AssetTypeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/asset-types")
public class AssetTypeController {

    private final AssetTypeService assetTypeService;

    public AssetTypeController(AssetTypeService assetTypeService) {
        this.assetTypeService = assetTypeService;
    }

    @GetMapping
    public List<AssetType> getAllAssetTypes() {
        return assetTypeService.getAllAssetTypes();
    }

    @GetMapping("/{id}")
    public ResponseEntity<AssetType> getAssetTypeById(@PathVariable Long id) {
        return assetTypeService.getAssetTypeById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public AssetType createAssetType(@RequestBody AssetType assetType) {
        return assetTypeService.createAssetType(assetType);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AssetType> updateAssetType(@PathVariable Long id, @RequestBody AssetType assetType) {
        try {
            AssetType updated = assetTypeService.updateAssetType(id, assetType);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAssetType(@PathVariable Long id) {
        assetTypeService.deleteAssetType(id);
        return ResponseEntity.noContent().build();
    }
}
