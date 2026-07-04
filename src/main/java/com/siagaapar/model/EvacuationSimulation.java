package com.siagaapar.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "evacuation_simulations")
public class EvacuationSimulation {

    public enum Context {
        HOME, SCHOOL, OFFICE
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Context context;

    @Column(name = "step_order", nullable = false)
    private Integer stepOrder;

    @Column(name = "step_title", nullable = false)
    private String stepTitle;

    @Column(name = "step_description", columnDefinition = "TEXT", nullable = false)
    private String stepDescription;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    public EvacuationSimulation() {}

    public EvacuationSimulation(Context context, Integer stepOrder, String stepTitle, String stepDescription) {
        this.context = context;
        this.stepOrder = stepOrder;
        this.stepTitle = stepTitle;
        this.stepDescription = stepDescription;
    }

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Context getContext() { return context; }
    public void setContext(Context context) { this.context = context; }
    public Integer getStepOrder() { return stepOrder; }
    public void setStepOrder(Integer stepOrder) { this.stepOrder = stepOrder; }
    public String getStepTitle() { return stepTitle; }
    public void setStepTitle(String stepTitle) { this.stepTitle = stepTitle; }
    public String getStepDescription() { return stepDescription; }
    public void setStepDescription(String stepDescription) { this.stepDescription = stepDescription; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
