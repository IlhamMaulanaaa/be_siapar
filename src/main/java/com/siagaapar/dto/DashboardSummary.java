package com.siagaapar.dto;

public class DashboardSummary {

    private long totalApar;
    private long activeApar;
    private long damagedApar;
    private long nearExpiredApar;
    private long totalInspections;
    private long pendingReports;

    public DashboardSummary() {}

    public DashboardSummary(long totalApar, long activeApar, long damagedApar,
                            long nearExpiredApar, long totalInspections, long pendingReports) {
        this.totalApar = totalApar;
        this.activeApar = activeApar;
        this.damagedApar = damagedApar;
        this.nearExpiredApar = nearExpiredApar;
        this.totalInspections = totalInspections;
        this.pendingReports = pendingReports;
    }

    public long getTotalApar() { return totalApar; }
    public void setTotalApar(long totalApar) { this.totalApar = totalApar; }
    public long getActiveApar() { return activeApar; }
    public void setActiveApar(long activeApar) { this.activeApar = activeApar; }
    public long getDamagedApar() { return damagedApar; }
    public void setDamagedApar(long damagedApar) { this.damagedApar = damagedApar; }
    public long getNearExpiredApar() { return nearExpiredApar; }
    public void setNearExpiredApar(long nearExpiredApar) { this.nearExpiredApar = nearExpiredApar; }
    public long getTotalInspections() { return totalInspections; }
    public void setTotalInspections(long totalInspections) { this.totalInspections = totalInspections; }
    public long getPendingReports() { return pendingReports; }
    public void setPendingReports(long pendingReports) { this.pendingReports = pendingReports; }
}
