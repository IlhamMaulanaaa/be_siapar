package com.siagaapar.service;

import com.siagaapar.dto.DashboardSummary;
import com.siagaapar.model.alatpemadam.AparStatus;
import com.siagaapar.repository.AparRepository;
import com.siagaapar.repository.DamageReportRepository;
import com.siagaapar.repository.InspectionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class DashboardService {

    private final AparRepository aparRepository;
    private final InspectionRepository inspectionRepository;
    private final DamageReportRepository damageReportRepository;
    private final AparService aparService;

    public DashboardService(AparRepository aparRepository,
                            InspectionRepository inspectionRepository,
                            DamageReportRepository damageReportRepository,
                            AparService aparService) {
        this.aparRepository = aparRepository;
        this.inspectionRepository = inspectionRepository;
        this.damageReportRepository = damageReportRepository;
        this.aparService = aparService;
    }

    public DashboardSummary getSummary() {
        List<com.siagaapar.model.alatpemadam.AlatPemadam> allApars = aparService.getAllApars();
        long totalApar = allApars.size();
        long activeApar = aparRepository.countByStatus(AparStatus.ACTIVE);
        long damagedApar = aparRepository.countByStatus(AparStatus.DAMAGED);
        long nearExpiredApar = 0;
        LocalDate now = LocalDate.now();

        for (int i = 0; i < allApars.size(); i++) {
            var apar = allApars.get(i);
            if (apar.getExpiredDate() != null) {
                long months = ChronoUnit.MONTHS.between(now, apar.getExpiredDate());
                if (months <= 3 && months >= 0) {
                    nearExpiredApar++;
                }
            }
        }

        long totalInspections = inspectionRepository.count();
        long pendingReports = damageReportRepository.countByStatus(
            com.siagaapar.model.DamageReport.ReportStatus.PENDING
        );

        return new DashboardSummary(totalApar, activeApar, damagedApar,
                nearExpiredApar, totalInspections, pendingReports);
    }
}
