package com.app.assetApp.service;

import com.app.assetApp.dto.AssetCreateRequest;
import com.app.assetApp.dto.AssetUpdateRequest;
import com.app.assetApp.entity.Asset;
import com.app.assetApp.repository.AssetRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AssetService {

    private final AssetRepository assetRepository;

    public AssetService(AssetRepository assetRepository) {
        this.assetRepository = assetRepository;
    }

    @Transactional
    public Asset create(AssetCreateRequest request) {
        Asset asset = new Asset();
        asset.setName(request.getName());
        asset.setDescription(request.getDescription());
        asset.setSerialNumber(request.getSerialNumber());
        asset.setCategory(request.getCategory());
        return assetRepository.save(asset);
    }

    public List<Asset> findAll() {
        return assetRepository.findAll();
    }

    public List<Asset> searchByName(String name) {
        if (name == null || name.isBlank()) {
            return assetRepository.findAll();
        }
        return assetRepository.findByNameContainingIgnoreCase(name.trim());
    }

    public Asset findById(Long id) {
        return assetRepository.findById(id).orElse(null);
    }

    @Transactional
    public Asset update(Long id, AssetUpdateRequest request) {
        Asset asset = assetRepository.findById(id).orElse(null);
        if (asset == null) {
            return null;
        }
        request.getName().ifPresent(asset::setName);
        request.getDescription().ifPresent(asset::setDescription);
        request.getSerialNumber().ifPresent(asset::setSerialNumber);
        request.getCategory().ifPresent(asset::setCategory);
        asset.setUpdatedAt(Instant.now());
        return assetRepository.save(asset);
    }

    @Transactional
    public boolean softDelete(Long id) {
        Asset asset = assetRepository.findById(id).orElse(null);
        if (asset == null) {
            return false;
        }
        asset.setDeletedAt(Instant.now());
        assetRepository.save(asset);
        return true;
    }
}
