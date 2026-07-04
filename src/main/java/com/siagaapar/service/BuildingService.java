package com.siagaapar.service;

import com.siagaapar.model.Building;
import com.siagaapar.repository.BuildingRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BuildingService {

    private final BuildingRepository buildingRepository;

    public BuildingService(BuildingRepository buildingRepository) {
        this.buildingRepository = buildingRepository;
    }

    public List<Building> getAllBuildings() {
        List<Building> buildings = new ArrayList<>();
        for (Building b : buildingRepository.findAll()) {
            buildings.add(b);
        }
        return buildings;
    }

    public Building getBuildingById(Long id) {
        return buildingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Building not found"));
    }

    public Building createBuilding(Building building) {
        return buildingRepository.save(building);
    }

    public Building updateBuilding(Long id, Building updated) {
        Building existing = getBuildingById(id);
        existing.setName(updated.getName());
        existing.setAddress(updated.getAddress());
        existing.setLatitude(updated.getLatitude());
        existing.setLongitude(updated.getLongitude());
        return buildingRepository.save(existing);
    }

    public void deleteBuilding(Long id) {
        buildingRepository.deleteById(id);
    }
}
