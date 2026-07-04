package com.siagaapar.model.alatpemadam;

import com.siagaapar.model.AparPoint;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "apar_co2")
@DiscriminatorValue("CO2")
public class AparCO2 extends AlatPemadam {

    public AparCO2() {
        super();
    }

    public AparCO2(String code, AparPoint location, LocalDate manufacturedDate,
                   LocalDate expiredDate) {
        super(code, location, manufacturedDate, expiredDate);
    }

    @Override
    public String getInstruksiPenggunaan() {
        return "1. Cabut pin pengaman.\n2. Arahkan corong ke sumber api.\n3. Jangan pegang corong (suhu sangat dingin).\n4. Tekan tuas untuk menyemprotkan CO2.\n5. Semprotkan hingga api padam.";
    }
}
