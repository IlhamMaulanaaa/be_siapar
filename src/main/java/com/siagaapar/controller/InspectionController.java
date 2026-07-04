package com.siagaapar.controller;

import com.siagaapar.dto.ApiResponse;
import com.siagaapar.dto.InspectionRequest;
import com.siagaapar.model.Inspection;
import com.siagaapar.service.InspectionService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class InspectionController {

    private final InspectionService inspectionService;

    public InspectionController(InspectionService inspectionService) {
        this.inspectionService = inspectionService;
    }

    @PostMapping("/inspections")
    public ResponseEntity<ApiResponse<Inspection>> createInspection(@Valid @RequestBody InspectionRequest request) {
        Inspection inspection = inspectionService.createInspection(request);
        return ResponseEntity.ok(ApiResponse.success("Inspeksi berhasil disimpan", inspection));
    }

    @GetMapping("/apars/{id}/inspections")
    public ResponseEntity<ApiResponse<List<Inspection>>> getInspectionsByApar(@PathVariable Long id) {
        List<Inspection> inspections = inspectionService.getInspectionsByApar(id);
        return ResponseEntity.ok(ApiResponse.success(inspections));
    }
}
