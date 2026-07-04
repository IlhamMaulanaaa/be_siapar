package com.siagaapar.repository;

import com.siagaapar.model.DamageReport;

public interface DamageReportRepository extends BaseRepository<DamageReport, Long> {
    long countByStatus(DamageReport.ReportStatus status);
}
