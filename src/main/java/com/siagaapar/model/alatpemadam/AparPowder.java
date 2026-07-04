package com.siagaapar.model.alatpemadam;

import com.siagaapar.model.AparPoint;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "apar_powder")
@DiscriminatorValue("POWDER")
public class AparPowder extends AlatPemadam {

    @Column(name = "capacity_kg")
    private Double capacityKg;

    public AparPowder() {
        super();
    }

    public AparPowder(String code, AparPoint location, LocalDate manufacturedDate,
                      LocalDate expiredDate, Double capacityKg) {
        super(code, location, manufacturedDate, expiredDate);
        this.capacityKg = capacityKg;
    }

    @Override
    public String getInstruksiPenggunaan() {
        return "1. Tarik pin pengaman.\n2. Arahkan selang ke dasar api.\n3. Tekan tuas untuk menyemprotkan bubuk kimia kering.\n4. Sapukan secara merata hingga api padam.";
    }

    public Double getCapacityKg() { return capacityKg; }
    public void setCapacityKg(Double capacityKg) { this.capacityKg = capacityKg; }
}
