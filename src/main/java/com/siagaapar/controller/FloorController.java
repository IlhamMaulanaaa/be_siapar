package com.siagaapar.controller;

import com.siagaapar.dto.ApiResponse;
import com.siagaapar.model.Floor;
import com.siagaapar.service.FloorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class FloorController {

    private final FloorService floorService;

    public FloorController(FloorService floorService) {
        this.floorService = floorService;
    }

    @GetMapping("/buildings/{buildingId}/floors")
    public ResponseEntity<ApiResponse<List<Floor>>> getFloorsByBuilding(@PathVariable Long buildingId) {
        List<Floor> floors = floorService.getFloorsByBuilding(buildingId);
        return ResponseEntity.ok(ApiResponse.success(floors));
    }

    @PostMapping("/floors")
    public ResponseEntity<ApiResponse<Floor>> createFloor(@RequestBody Floor floor) {
        Floor created = floorService.createFloor(floor);
        return ResponseEntity.ok(ApiResponse.success("Lantai berhasil ditambahkan", created));
    }

    @PutMapping("/floors/{id}")
    public ResponseEntity<ApiResponse<Floor>> updateFloor(@PathVariable Long id, @RequestBody Floor floor) {
        Floor updated = floorService.updateFloor(id, floor);
        return ResponseEntity.ok(ApiResponse.success("Lantai berhasil diperbarui", updated));
    }

    @DeleteMapping("/floors/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteFloor(@PathVariable Long id) {
        floorService.deleteFloor(id);
        return ResponseEntity.ok(ApiResponse.success("Lantai berhasil dihapus", null));
    }
}
