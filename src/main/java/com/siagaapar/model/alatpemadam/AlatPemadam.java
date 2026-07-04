package com.siagaapar.model.alatpemadam;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.siagaapar.model.AparPoint;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "apars")
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "apar_type", discriminatorType = DiscriminatorType.STRING)
public abstract class AlatPemadam {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String code;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "apar_point_id", nullable = false)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private AparPoint location;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AparStatus status;

    @Column(name = "manufactured_date")
    private LocalDate manufacturedDate;

    @Column(name = "expired_date")
    private LocalDate expiredDate;

    @Column(name = "last_inspected_at")
    private LocalDate lastInspectedAt;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public AlatPemadam() {}

    public AlatPemadam(String code, AparPoint location, LocalDate manufacturedDate, LocalDate expiredDate) {
        this.code = code;
        this.location = location;
        this.status = AparStatus.ACTIVE;
        this.manufacturedDate = manufacturedDate;
        this.expiredDate = expiredDate;
        this.lastInspectedAt = null;
    }

    public abstract String getInstruksiPenggunaan();

    @Transient
    public String getType() {
        return this.getClass().getAnnotation(DiscriminatorValue.class) != null
            ? this.getClass().getAnnotation(DiscriminatorValue.class).value()
            : "UNKNOWN";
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
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public AparPoint getLocation() { return location; }
    public void setLocation(AparPoint location) { this.location = location; }
    public AparStatus getStatus() { return status; }
    public void setStatus(AparStatus status) { this.status = status; }
    public LocalDate getManufacturedDate() { return manufacturedDate; }
    public void setManufacturedDate(LocalDate manufacturedDate) { this.manufacturedDate = manufacturedDate; }
    public LocalDate getExpiredDate() { return expiredDate; }
    public void setExpiredDate(LocalDate expiredDate) { this.expiredDate = expiredDate; }
    public LocalDate getLastInspectedAt() { return lastInspectedAt; }
    public void setLastInspectedAt(LocalDate lastInspectedAt) { this.lastInspectedAt = lastInspectedAt; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
}
