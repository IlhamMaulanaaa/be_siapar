package com.siagaapar.controller;

import com.siagaapar.dto.ApiResponse;
import com.siagaapar.model.AparPoint;
import com.siagaapar.service.AparPointService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class AparPointController {

    private final AparPointService aparPointService;

    public AparPointController(AparPointService aparPointService) {
        this.aparPointService = aparPointService;
    }

    @GetMapping("/floors/{floorId}/points")
    public ResponseEntity<ApiResponse<List<AparPoint>>> getPointsByFloor(@PathVariable Long floorId) {
        List<AparPoint> points = aparPointService.getPointsByFloor(floorId);
        return ResponseEntity.ok(ApiResponse.success(points));
    }

    @PostMapping("/apar-points")
    public ResponseEntity<ApiResponse<AparPoint>> createPoint(@RequestBody AparPoint point) {
        AparPoint created = aparPointService.createPoint(point);
        return ResponseEntity.ok(ApiResponse.success("Titik APAR berhasil ditambahkan", created));
    }

    @PutMapping("/apar-points/{id}")
    public ResponseEntity<ApiResponse<AparPoint>> updatePoint(@PathVariable Long id, @RequestBody AparPoint point) {
        AparPoint updated = aparPointService.updatePoint(id, point);
        return ResponseEntity.ok(ApiResponse.success("Titik APAR berhasil diperbarui", updated));
    }

    @DeleteMapping("/apar-points/{id}")
    public ResponseEntity<ApiResponse<Void>> deletePoint(@PathVariable Long id) {
        aparPointService.deletePoint(id);
        return ResponseEntity.ok(ApiResponse.success("Titik APAR berhasil dihapus", null));
    }
}
