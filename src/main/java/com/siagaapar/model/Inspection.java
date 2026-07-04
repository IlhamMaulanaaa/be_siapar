package com.siagaapar.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.siagaapar.model.alatpemadam.AlatPemadam;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "inspections")
public class Inspection {

    public enum OverallResult {
        PASS, FAIL
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "apar_id", nullable = false)
    @JsonIgnoreProperties({"location", "hibernateLazyInitializer", "handler"})
    private AlatPemadam apar;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "inspector_id", nullable = false)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private User inspector;

    @Column(name = "pressure_normal", nullable = false)
    private Boolean pressureNormal;

    @Column(name = "seal_intact", nullable = false)
    private Boolean sealIntact;

    @Column(name = "tube_not_rusty", nullable = false)
    private Boolean tubeNotRusty;

    @Column(name = "hose_good", nullable = false)
    private Boolean hoseGood;

    @Enumerated(EnumType.STRING)
    @Column(name = "overall_result", nullable = false)
    private OverallResult overallResult;

    @Column(columnDefinition = "TEXT")
    private String notes;

    @Column(name = "inspected_at", nullable = false)
    private LocalDateTime inspectedAt;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    public Inspection() {}

    public Inspection(AlatPemadam apar, User inspector, Boolean pressureNormal,
                      Boolean sealIntact, Boolean tubeNotRusty, Boolean hoseGood,
                      String notes) {
        this.apar = apar;
        this.inspector = inspector;
        this.pressureNormal = pressureNormal;
        this.sealIntact = sealIntact;
        this.tubeNotRusty = tubeNotRusty;
        this.hoseGood = hoseGood;
        this.overallResult = this.hitungHasil();
        this.notes = notes;
        this.inspectedAt = LocalDateTime.now();
    }

    public OverallResult hitungHasil() {
        if (this.pressureNormal && this.sealIntact && this.tubeNotRusty && this.hoseGood) {
            return OverallResult.PASS;
        }
        return OverallResult.FAIL;
    }

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public AlatPemadam getApar() { return apar; }
    public void setApar(AlatPemadam apar) { this.apar = apar; }
    public User getInspector() { return inspector; }
    public void setInspector(User inspector) { this.inspector = inspector; }
    public Boolean getPressureNormal() { return pressureNormal; }
    public void setPressureNormal(Boolean pressureNormal) { this.pressureNormal = pressureNormal; }
    public Boolean getSealIntact() { return sealIntact; }
    public void setSealIntact(Boolean sealIntact) { this.sealIntact = sealIntact; }
    public Boolean getTubeNotRusty() { return tubeNotRusty; }
    public void setTubeNotRusty(Boolean tubeNotRusty) { this.tubeNotRusty = tubeNotRusty; }
    public Boolean getHoseGood() { return hoseGood; }
    public void setHoseGood(Boolean hoseGood) { this.hoseGood = hoseGood; }
    public OverallResult getOverallResult() { return overallResult; }
    public void setOverallResult(OverallResult overallResult) { this.overallResult = overallResult; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
    public LocalDateTime getInspectedAt() { return inspectedAt; }
    public void setInspectedAt(LocalDateTime inspectedAt) { this.inspectedAt = inspectedAt; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
