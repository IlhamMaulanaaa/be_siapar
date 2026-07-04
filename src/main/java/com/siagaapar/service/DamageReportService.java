package com.siagaapar.service;

import com.siagaapar.model.DamageReport;
import com.siagaapar.model.User;
import com.siagaapar.model.alatpemadam.AlatPemadam;
import com.siagaapar.model.AparPoint;
import com.siagaapar.repository.DamageReportRepository;
import com.siagaapar.service.contract.Reportable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class DamageReportService implements Reportable {

    private final DamageReportRepository damageReportRepository;
    private final AparService aparService;
    private final AparPointService aparPointService;
    private final UserService userService;

    public DamageReportService(DamageReportRepository damageReportRepository,
                               AparService aparService,
                               AparPointService aparPointService,
                               UserService userService) {
        this.damageReportRepository = damageReportRepository;
        this.aparService = aparService;
        this.aparPointService = aparPointService;
        this.userService = userService;
    }

    @Override
    public DamageReport submitReport(DamageReport report) {
        report.setStatus(DamageReport.ReportStatus.PENDING);
        return damageReportRepository.save(report);
    }

    public DamageReport submitReportWithPhoto(Long aparId, Long aparPointId,
                                               String reporterName, String reporterContact,
                                               String description, MultipartFile photo) {
        AlatPemadam apar = null;
        if (aparId != null) {
            try {
                apar = aparService.getAparById(aparId);
            } catch (Exception e) {
                apar = null;
            }
        }

        AparPoint point = aparPointService.getAparPointById(aparPointId);

        String photoPath = null;
        if (photo != null && !photo.isEmpty()) {
            try {
                String uploadDir = "uploads/photos";
                Path uploadPath = Paths.get(uploadDir);
                if (!Files.exists(uploadPath)) {
                    Files.createDirectories(uploadPath);
                }

                String filename = UUID.randomUUID().toString() + "_" + photo.getOriginalFilename();
                Path filePath = uploadPath.resolve(filename);
                Files.copy(photo.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
                photoPath = filename;
            } catch (IOException e) {
                throw new RuntimeException("Gagal mengupload foto: " + e.getMessage());
            }
        }

        DamageReport report = new DamageReport(apar, point, reporterName, reporterContact, photoPath, description);
        return damageReportRepository.save(report);
    }

    @Override
    public DamageReport updateStatus(Long reportId, String newStatus, Long handlerId) {
        DamageReport report = damageReportRepository.findById(reportId)
                .orElseThrow(() -> new RuntimeException("Laporan tidak ditemukan"));

        try {
            DamageReport.ReportStatus status = DamageReport.ReportStatus.valueOf(newStatus.toUpperCase());
            report.setStatus(status);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Status tidak valid: " + newStatus);
        }

        if (handlerId != null) {
            User handler = userService.getUserById(handlerId);
            report.setHandledBy(handler);
        }

        return damageReportRepository.save(report);
    }

    @Override
    public List<DamageReport> getAllReports() {
        List<DamageReport> list = new ArrayList<>();
        for (DamageReport r : damageReportRepository.findAll()) {
            list.add(r);
        }
        return list;
    }

    public long getPendingReportCount() {
        return damageReportRepository.countByStatus(DamageReport.ReportStatus.PENDING);
    }

    public void deleteReport(Long id) {
        DamageReport report = damageReportRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Laporan tidak ditemukan"));
        if (report.getPhotoPath() != null) {
            try {
                Path path = Paths.get("uploads/photos").resolve(report.getPhotoPath());
                Files.deleteIfExists(path);
            } catch (IOException e) {
                // Ignore file deletion error to prevent transaction rollback
            }
        }
        damageReportRepository.delete(report);
    }
}
