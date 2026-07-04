package com.siagaapar.service.contract;

import com.siagaapar.model.DamageReport;
import java.util.List;

public interface Reportable {
    DamageReport submitReport(DamageReport report);
    DamageReport updateStatus(Long reportId, String newStatus, Long handlerId);
    List<DamageReport> getAllReports();
}
