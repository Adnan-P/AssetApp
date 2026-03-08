package com.app.assetApp.controller;

import com.app.assetApp.dto.AssetCreateRequest;
import com.app.assetApp.dto.AssetResponse;
import com.app.assetApp.dto.AssetUpdateRequest;
import com.app.assetApp.entity.Asset;
import com.app.assetApp.service.AssetService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/assets")
public class AssetController {

    private final AssetService assetService;

    public AssetController(AssetService assetService) {
        this.assetService = assetService;
    }

    @PostMapping
    public ResponseEntity<AssetResponse> create(@Valid @RequestBody AssetCreateRequest request) {
        Asset asset = assetService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(AssetResponse.from(asset));
    }

    @GetMapping
    public ResponseEntity<List<AssetResponse>> getAll(
            @RequestParam(required = false) String search) {
        List<Asset> assets = search != null && !search.isBlank()
                ? assetService.searchByName(search)
                : assetService.findAll();
        List<AssetResponse> body = assets.stream()
                .map(AssetResponse::from)
                .collect(Collectors.toList());
        return ResponseEntity.ok(body);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AssetResponse> getById(@PathVariable Long id) {
        Asset asset = assetService.findById(id);
        if (asset == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(AssetResponse.from(asset));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<AssetResponse> update(@PathVariable Long id,
                                                 @RequestBody AssetUpdateRequest request) {
        Asset asset = assetService.update(id, request);
        if (asset == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(AssetResponse.from(asset));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        boolean deleted = assetService.softDelete(id);
        if (!deleted) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
