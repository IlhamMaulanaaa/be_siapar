package com.siagaapar.controller;

import com.siagaapar.dto.ApiResponse;
import com.siagaapar.model.Building;
import com.siagaapar.model.alatpemadam.AlatPemadam;
import com.siagaapar.service.AparService;
import com.siagaapar.service.BuildingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/buildings")
public class BuildingController {

    private final BuildingService buildingService;
    private final AparService aparService;

    public BuildingController(BuildingService buildingService, AparService aparService) {
        this.buildingService = buildingService;
        this.aparService = aparService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Building>>> getAllBuildings() {
        List<Building> buildings = buildingService.getAllBuildings();
        return ResponseEntity.ok(ApiResponse.success(buildings));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Building>> getBuilding(@PathVariable Long id) {
        Building building = buildingService.getBuildingById(id);
        return ResponseEntity.ok(ApiResponse.success(building));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Building>> createBuilding(@RequestBody Building building) {
        Building created = buildingService.createBuilding(building);
        return ResponseEntity.ok(ApiResponse.success("Gedung berhasil ditambahkan", created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Building>> updateBuilding(@PathVariable Long id, @RequestBody Building building) {
        Building updated = buildingService.updateBuilding(id, building);
        return ResponseEntity.ok(ApiResponse.success("Gedung berhasil diperbarui", updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteBuilding(@PathVariable Long id) {
        buildingService.deleteBuilding(id);
        return ResponseEntity.ok(ApiResponse.success("Gedung berhasil dihapus", null));
    }

    @GetMapping("/{id}/apars")
    public ResponseEntity<ApiResponse<List<AlatPemadam>>> getAparsByBuilding(@PathVariable Long id) {
        List<AlatPemadam> apars = aparService.getAparsByBuilding(id);
        return ResponseEntity.ok(ApiResponse.success(apars));
    }
}
