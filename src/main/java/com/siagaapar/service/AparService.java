package com.siagaapar.service;

import com.siagaapar.dto.AparRequest;
import com.siagaapar.exception.AparNotFoundException;
import com.siagaapar.model.AparPoint;
import com.siagaapar.model.alatpemadam.AlatPemadam;
import com.siagaapar.model.alatpemadam.AparCO2;
import com.siagaapar.model.alatpemadam.AparPowder;
import com.siagaapar.model.alatpemadam.AparStatus;
import com.siagaapar.repository.AparPointRepository;
import com.siagaapar.repository.AparRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class AparService {

    private final AparRepository aparRepository;
    private final AparPointRepository aparPointRepository;

    public AparService(AparRepository aparRepository, AparPointRepository aparPointRepository) {
        this.aparRepository = aparRepository;
        this.aparPointRepository = aparPointRepository;
    }

    public List<AlatPemadam> getAllApars() {
        List<AlatPemadam> list = new ArrayList<>();
        for (AlatPemadam a : aparRepository.findAll()) {
            list.add(a);
        }
        return list;
    }

    public AlatPemadam getAparByCode(String code) {
        return aparRepository.findByCode(code)
                .orElseThrow(() -> new AparNotFoundException(code));
    }

    public AlatPemadam getAparById(Long id) {
        return aparRepository.findById(id)
                .orElseThrow(() -> new AparNotFoundException(id));
    }

    public List<AlatPemadam> getAparsByBuilding(Long buildingId) {
        List<AlatPemadam> list = new ArrayList<>();
        for (AlatPemadam a : aparRepository.findByLocationFloorBuildingId(buildingId)) {
            list.add(a);
        }
        return list;
    }

    public AlatPemadam createApar(AparRequest request) {
        AparPoint point = aparPointRepository.findById(request.getAparPointId())
                .orElseThrow(() -> new RuntimeException("AparPoint not found"));

        LocalDate manufactured = LocalDate.parse(request.getManufacturedDate());
        LocalDate expired = LocalDate.parse(request.getExpiredDate());

        AlatPemadam apar;
        String type = request.getType().toUpperCase();

        switch (type) {
            case "POWDER":
                apar = new AparPowder(
                    request.getCode(), point, manufactured, expired,
                    request.getCapacityKg() != null ? request.getCapacityKg() : 4.0
                );
                break;
            case "CO2":
                apar = new AparCO2(
                    request.getCode(), point, manufactured, expired
                );
                break;
            default:
                throw new IllegalArgumentException("Tipe APAR tidak dikenal: " + type);
        }

        return aparRepository.save(apar);
    }

    public AlatPemadam updateApar(Long id, AparRequest request) {
        AlatPemadam existing = getAparById(id);

        AparPoint point = aparPointRepository.findById(request.getAparPointId())
                .orElseThrow(() -> new RuntimeException("AparPoint not found"));

        existing.setCode(request.getCode());
        existing.setLocation(point);
        existing.setManufacturedDate(LocalDate.parse(request.getManufacturedDate()));
        existing.setExpiredDate(LocalDate.parse(request.getExpiredDate()));

        if (existing instanceof AparPowder && request.getCapacityKg() != null) {
            ((AparPowder) existing).setCapacityKg(request.getCapacityKg());
        }

        updateAparStatus(existing);
        return aparRepository.save(existing);
    }

    public void deleteApar(Long id) {
        AlatPemadam apar = getAparById(id);
        aparRepository.delete(apar);
    }

    public void updateAparStatus(AlatPemadam apar) {
        LocalDate now = LocalDate.now();

        if (apar.getExpiredDate() != null && apar.getExpiredDate().isBefore(now)) {
            apar.setStatus(AparStatus.EXPIRED);
        } else if (apar.getStatus() == AparStatus.DAMAGED) {
            return;
        } else {
            apar.setStatus(AparStatus.ACTIVE);
        }
    }

    public String getInstruksiByCode(String code) {
        AlatPemadam apar = getAparByCode(code);
        return apar.getInstruksiPenggunaan();
    }
}
