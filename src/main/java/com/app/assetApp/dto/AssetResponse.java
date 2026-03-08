package com.app.assetApp.dto;

import com.app.assetApp.entity.Asset;

import java.time.Instant;

public class AssetResponse {

    private Long id;
    private String name;
    private String description;
    private String serialNumber;
    private String category;
    private Instant createdAt;
    private Instant updatedAt;

    public static AssetResponse from(Asset asset) {
        AssetResponse r = new AssetResponse();
        r.setId(asset.getId());
        r.setName(asset.getName());
        r.setDescription(asset.getDescription());
        r.setSerialNumber(asset.getSerialNumber());
        r.setCategory(asset.getCategory());
        r.setCreatedAt(asset.getCreatedAt());
        r.setUpdatedAt(asset.getUpdatedAt());
        return r;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }
}
