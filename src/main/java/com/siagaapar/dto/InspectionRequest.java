package com.siagaapar.dto;

import jakarta.validation.constraints.NotNull;

public class InspectionRequest {

    @NotNull
    private Long aparId;

    @NotNull
    private Long inspectorId;

    @NotNull
    private Boolean pressureNormal;

    @NotNull
    private Boolean sealIntact;

    @NotNull
    private Boolean tubeNotRusty;

    @NotNull
    private Boolean hoseGood;

    private String notes;

    public InspectionRequest() {}

    public InspectionRequest(Long aparId, Long inspectorId, Boolean pressureNormal,
                             Boolean sealIntact, Boolean tubeNotRusty, Boolean hoseGood, String notes) {
        this.aparId = aparId;
        this.inspectorId = inspectorId;
        this.pressureNormal = pressureNormal;
        this.sealIntact = sealIntact;
        this.tubeNotRusty = tubeNotRusty;
        this.hoseGood = hoseGood;
        this.notes = notes;
    }

    public Long getAparId() { return aparId; }
    public void setAparId(Long aparId) { this.aparId = aparId; }
    public Long getInspectorId() { return inspectorId; }
    public void setInspectorId(Long inspectorId) { this.inspectorId = inspectorId; }
    public Boolean getPressureNormal() { return pressureNormal; }
    public void setPressureNormal(Boolean pressureNormal) { this.pressureNormal = pressureNormal; }
    public Boolean getSealIntact() { return sealIntact; }
    public void setSealIntact(Boolean sealIntact) { this.sealIntact = sealIntact; }
    public Boolean getTubeNotRusty() { return tubeNotRusty; }
    public void setTubeNotRusty(Boolean tubeNotRusty) { this.tubeNotRusty = tubeNotRusty; }
    public Boolean getHoseGood() { return hoseGood; }
    public void setHoseGood(Boolean hoseGood) { this.hoseGood = hoseGood; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
