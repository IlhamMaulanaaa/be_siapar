package com.siagaapar.service;

import com.siagaapar.model.Building;
import com.siagaapar.model.Floor;
import com.siagaapar.repository.BuildingRepository;
import com.siagaapar.repository.FloorRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class FloorService {

    private final FloorRepository floorRepository;
    private final BuildingRepository buildingRepository;

    public FloorService(FloorRepository floorRepository, BuildingRepository buildingRepository) {
        this.floorRepository = floorRepository;
        this.buildingRepository = buildingRepository;
    }

    public List<Floor> getFloorsByBuilding(Long buildingId) {
        List<Floor> list = new ArrayList<>();
        for (Floor f : floorRepository.findByBuildingId(buildingId)) {
            list.add(f);
        }
        return list;
    }

    public Floor createFloor(Floor floor) {
        if (floor.getBuilding() != null && floor.getBuilding().getId() != null) {
            Building building = buildingRepository.findById(floor.getBuilding().getId())
                    .orElseThrow(() -> new RuntimeException("Building not found"));
            floor.setBuilding(building);
        }
        return floorRepository.save(floor);
    }

    public Floor updateFloor(Long id, Floor updated) {
        Floor existing = floorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Floor not found"));
        existing.setFloorNumber(updated.getFloorNumber());
        existing.setFloorName(updated.getFloorName());
        if (updated.getBuilding() != null && updated.getBuilding().getId() != null) {
            Building building = buildingRepository.findById(updated.getBuilding().getId())
                    .orElseThrow(() -> new RuntimeException("Building not found"));
            existing.setBuilding(building);
        }
        return floorRepository.save(existing);
    }

    public void deleteFloor(Long id) {
        floorRepository.deleteById(id);
    }
}
