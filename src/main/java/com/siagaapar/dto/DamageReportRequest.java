package com.siagaapar.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class DamageReportRequest {

    private Long aparId;

    @NotNull
    private Long aparPointId;

    private String reporterName;

    private String reporterContact;

    @NotBlank
    private String description;

    public DamageReportRequest() {}

    public DamageReportRequest(Long aparId, Long aparPointId, String reporterName,
                               String reporterContact, String description) {
        this.aparId = aparId;
        this.aparPointId = aparPointId;
        this.reporterName = reporterName;
        this.reporterContact = reporterContact;
        this.description = description;
    }

    public Long getAparId() { return aparId; }
    public void setAparId(Long aparId) { this.aparId = aparId; }
    public Long getAparPointId() { return aparPointId; }
    public void setAparPointId(Long aparPointId) { this.aparPointId = aparPointId; }
    public String getReporterName() { return reporterName; }
    public void setReporterName(String reporterName) { this.reporterName = reporterName; }
    public String getReporterContact() { return reporterContact; }
    public void setReporterContact(String reporterContact) { this.reporterContact = reporterContact; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
