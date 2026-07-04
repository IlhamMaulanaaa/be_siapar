package com.siagaapar.controller;

import com.siagaapar.dto.ApiResponse;
import com.siagaapar.dto.DamageReportRequest;
import com.siagaapar.model.DamageReport;
import com.siagaapar.service.DamageReportService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/damage-reports")
public class DamageReportController {

    private final DamageReportService damageReportService;

    public DamageReportController(DamageReportService damageReportService) {
        this.damageReportService = damageReportService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<DamageReport>> createReport(
            @RequestParam(value = "aparId", required = false) Long aparId,
            @RequestParam("aparPointId") Long aparPointId,
            @RequestParam(value = "reporterName", required = false) String reporterName,
            @RequestParam(value = "reporterContact", required = false) String reporterContact,
            @RequestParam("description") String description,
            @RequestParam(value = "photo", required = false) MultipartFile photo) {

        DamageReport report = damageReportService.submitReportWithPhoto(
                aparId, aparPointId, reporterName, reporterContact, description, photo);
        return ResponseEntity.ok(ApiResponse.success("Laporan berhasil dikirim", report));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<DamageReport>>> getAllReports() {
        List<DamageReport> reports = damageReportService.getAllReports();
        return ResponseEntity.ok(ApiResponse.success(reports));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<ApiResponse<DamageReport>> updateStatus(
            @PathVariable Long id,
            @RequestParam String status,
            @RequestParam(required = false) Long handlerId) {
        DamageReport report = damageReportService.updateStatus(id, status, handlerId);
        return ResponseEntity.ok(ApiResponse.success("Status laporan diperbarui", report));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteReport(@PathVariable Long id) {
        damageReportService.deleteReport(id);
        return ResponseEntity.ok(ApiResponse.success("Laporan berhasil dihapus", null));
    }
}
