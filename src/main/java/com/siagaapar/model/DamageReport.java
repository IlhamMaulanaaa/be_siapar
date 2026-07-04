package com.siagaapar.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.siagaapar.model.alatpemadam.AlatPemadam;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "damage_reports")
public class DamageReport {

    public enum ReportStatus {
        PENDING, IN_REVIEW, RESOLVED, REJECTED
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "apar_id", nullable = true)
    @JsonIgnoreProperties({"location", "hibernateLazyInitializer", "handler"})
    private AlatPemadam apar;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "apar_point_id", nullable = false)
    @JsonIgnoreProperties({"floor", "hibernateLazyInitializer", "handler"})
    private AparPoint aparPoint;

    @Column(name = "reporter_name")
    private String reporterName;

    @Column(name = "reporter_contact")
    private String reporterContact;

    @Column(name = "photo_path")
    private String photoPath;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ReportStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "handled_by", nullable = true)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private User handledBy;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public DamageReport() {}

    public DamageReport(AlatPemadam apar, AparPoint aparPoint, String reporterName,
                        String reporterContact, String photoPath, String description) {
        this.apar = apar;
        this.aparPoint = aparPoint;
        this.reporterName = reporterName;
        this.reporterContact = reporterContact;
        this.photoPath = photoPath;
        this.description = description;
        this.status = ReportStatus.PENDING;
    }

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public AlatPemadam getApar() { return apar; }
    public void setApar(AlatPemadam apar) { this.apar = apar; }
    public AparPoint getAparPoint() { return aparPoint; }
    public void setAparPoint(AparPoint aparPoint) { this.aparPoint = aparPoint; }
    public String getReporterName() { return reporterName; }
    public void setReporterName(String reporterName) { this.reporterName = reporterName; }
    public String getReporterContact() { return reporterContact; }
    public void setReporterContact(String reporterContact) { this.reporterContact = reporterContact; }
    public String getPhotoPath() { return photoPath; }
    public void setPhotoPath(String photoPath) { this.photoPath = photoPath; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public ReportStatus getStatus() { return status; }
    public void setStatus(ReportStatus status) { this.status = status; }
    public User getHandledBy() { return handledBy; }
    public void setHandledBy(User handledBy) { this.handledBy = handledBy; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
}
