package com.siagaapar.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class AparRequest {

    @NotBlank
    private String code;

    @NotNull
    private Long aparPointId;

    @NotBlank
    private String type;

    private Double capacityKg;

    private String manufacturedDate;

    private String expiredDate;

    public AparRequest() {}

    public AparRequest(String code, Long aparPointId, String type, Double capacityKg,
                       String manufacturedDate, String expiredDate) {
        this.code = code;
        this.aparPointId = aparPointId;
        this.type = type;
        this.capacityKg = capacityKg;
        this.manufacturedDate = manufacturedDate;
        this.expiredDate = expiredDate;
    }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public Long getAparPointId() { return aparPointId; }
    public void setAparPointId(Long aparPointId) { this.aparPointId = aparPointId; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public Double getCapacityKg() { return capacityKg; }
    public void setCapacityKg(Double capacityKg) { this.capacityKg = capacityKg; }
    public String getManufacturedDate() { return manufacturedDate; }
    public void setManufacturedDate(String manufacturedDate) { this.manufacturedDate = manufacturedDate; }
    public String getExpiredDate() { return expiredDate; }
    public void setExpiredDate(String expiredDate) { this.expiredDate = expiredDate; }
}
