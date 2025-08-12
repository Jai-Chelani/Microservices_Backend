package com.example.asset_service.service;


import com.example.asset_service.entity.AssetType;
import com.example.asset_service.repository.AssetTypeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AssetTypeService {

    private final AssetTypeRepository assetTypeRepository;

    public AssetTypeService(AssetTypeRepository assetTypeRepository) {
        this.assetTypeRepository = assetTypeRepository;
    }

    public List<AssetType> getAllAssetTypes() {
        return assetTypeRepository.findAll();
    }

    public Optional<AssetType> getAssetTypeById(Long id) {
        return assetTypeRepository.findById(id);
    }

    public AssetType createAssetType(AssetType assetType) {
        return assetTypeRepository.save(assetType);
    }

    public AssetType updateAssetType(Long id, AssetType updatedAssetType) {
        Optional<AssetType> assetType =assetTypeRepository.findById(id) ;
                if(assetType.isPresent())
                {
                    return assetType.get();
                }
                else {
                    throw new RuntimeException("Asset Not Found");
                }
    }

    public void deleteAssetType(Long id) {
        assetTypeRepository.deleteById(id);
    }
}
