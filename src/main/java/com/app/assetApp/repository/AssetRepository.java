package com.app.assetApp.repository;

import com.app.assetApp.entity.Asset;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AssetRepository extends JpaRepository<Asset, Long> {

    List<Asset> findByNameContainingIgnoreCase(String name);
}
