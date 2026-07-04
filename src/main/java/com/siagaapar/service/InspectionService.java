package com.siagaapar.service;

import com.siagaapar.dto.InspectionRequest;
import com.siagaapar.exception.InvalidInspectionException;
import com.siagaapar.model.Inspection;
import com.siagaapar.model.User;
import com.siagaapar.model.alatpemadam.AlatPemadam;
import com.siagaapar.repository.InspectionRepository;
import com.siagaapar.service.contract.Inspectable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class InspectionService implements Inspectable {

    private final InspectionRepository inspectionRepository;
    private final AparService aparService;
    private final UserService userService;

    public InspectionService(InspectionRepository inspectionRepository,
                             AparService aparService,
                             UserService userService) {
        this.inspectionRepository = inspectionRepository;
        this.aparService = aparService;
        this.userService = userService;
    }

    @Override
    public boolean checkPressure(Double pressureValue) {
        if (pressureValue == null) {
            return false;
        }
        if (pressureValue >= 80.0) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public boolean checkSeal(boolean sealIntact) {
        return sealIntact;
    }

    @Override
    public boolean checkTube(boolean tubeNotRusty) {
        return tubeNotRusty;
    }

    @Override
    public boolean checkHose(boolean hoseGood) {
        return hoseGood;
    }

    public Inspection createInspection(InspectionRequest request) {
        if (request.getAparId() == null) {
            throw new InvalidInspectionException("APAR harus dipilih");
        }

        AlatPemadam apar = aparService.getAparById(request.getAparId());
        User inspector = userService.getUserById(request.getInspectorId());

        Inspection inspection = new Inspection(
            apar, inspector,
            request.getPressureNormal(),
            request.getSealIntact(),
            request.getTubeNotRusty(),
            request.getHoseGood(),
            request.getNotes()
        );

        if (inspection.getOverallResult() == Inspection.OverallResult.PASS) {
            apar.setLastInspectedAt(java.time.LocalDate.now());
            aparService.updateAparStatus(apar);
        }

        return inspectionRepository.save(inspection);
    }

    public List<Inspection> getInspectionsByApar(Long aparId) {
        List<Inspection> list = new ArrayList<>();
        for (Inspection i : inspectionRepository.findByAparIdOrderByInspectedAtDesc(aparId)) {
            list.add(i);
        }
        return list;
    }
}
