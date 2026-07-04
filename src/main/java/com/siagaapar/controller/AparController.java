package com.siagaapar.controller;

import com.siagaapar.dto.ApiResponse;
import com.siagaapar.dto.AparRequest;
import com.siagaapar.model.alatpemadam.AlatPemadam;
import com.siagaapar.service.AparService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/apars")
public class AparController {

    private final AparService aparService;

    public AparController(AparService aparService) {
        this.aparService = aparService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<AlatPemadam>>> getAllApars() {
        List<AlatPemadam> apars = aparService.getAllApars();
        return ResponseEntity.ok(ApiResponse.success(apars));
    }

    @GetMapping("/{code}")
    public ResponseEntity<ApiResponse<AlatPemadam>> getAparByCode(@PathVariable String code) {
        AlatPemadam apar = aparService.getAparByCode(code);
        return ResponseEntity.ok(ApiResponse.success(apar));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<AlatPemadam>> createApar(@Valid @RequestBody AparRequest request) {
        AlatPemadam apar = aparService.createApar(request);
        return ResponseEntity.ok(ApiResponse.success("APAR berhasil ditambahkan", apar));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<AlatPemadam>> updateApar(@PathVariable Long id,
                                                                @Valid @RequestBody AparRequest request) {
        AlatPemadam apar = aparService.updateApar(id, request);
        return ResponseEntity.ok(ApiResponse.success("APAR berhasil diperbarui", apar));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteApar(@PathVariable Long id) {
        aparService.deleteApar(id);
        return ResponseEntity.ok(ApiResponse.success("APAR berhasil dihapus", null));
    }
}
