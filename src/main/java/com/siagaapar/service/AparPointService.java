package com.siagaapar.service;

import com.siagaapar.model.AparPoint;
import com.siagaapar.model.Floor;
import com.siagaapar.repository.AparPointRepository;
import com.siagaapar.repository.FloorRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AparPointService {

    private final AparPointRepository aparPointRepository;
    private final FloorRepository floorRepository;

    public AparPointService(AparPointRepository aparPointRepository, FloorRepository floorRepository) {
        this.aparPointRepository = aparPointRepository;
        this.floorRepository = floorRepository;
    }

    public AparPoint getAparPointById(Long id) {
        return aparPointRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("AparPoint not found"));
    }

    public List<AparPoint> getPointsByFloor(Long floorId) {
        List<AparPoint> list = new ArrayList<>();
        for (AparPoint p : aparPointRepository.findByFloorId(floorId)) {
            list.add(p);
        }
        return list;
    }

    public AparPoint createPoint(AparPoint point) {
        if (point.getFloor() != null && point.getFloor().getId() != null) {
            Floor floor = floorRepository.findById(point.getFloor().getId())
                    .orElseThrow(() -> new RuntimeException("Floor not found"));
            point.setFloor(floor);
        }
        return aparPointRepository.save(point);
    }

    public AparPoint updatePoint(Long id, AparPoint updated) {
        AparPoint existing = aparPointRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("AparPoint not found"));
        existing.setPointName(updated.getPointName());
        existing.setLatitude(updated.getLatitude());
        existing.setLongitude(updated.getLongitude());
        if (updated.getFloor() != null && updated.getFloor().getId() != null) {
            Floor floor = floorRepository.findById(updated.getFloor().getId())
                    .orElseThrow(() -> new RuntimeException("Floor not found"));
            existing.setFloor(floor);
        }
        return aparPointRepository.save(existing);
    }

    public void deletePoint(Long id) {
        aparPointRepository.deleteById(id);
    }
}
