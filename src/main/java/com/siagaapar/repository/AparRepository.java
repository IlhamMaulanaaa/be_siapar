package com.siagaapar.repository;

import com.siagaapar.model.alatpemadam.AlatPemadam;
import java.util.List;
import java.util.Optional;

public interface AparRepository extends BaseRepository<AlatPemadam, Long> {
    Optional<AlatPemadam> findByCode(String code);
    List<AlatPemadam> findByLocationFloorBuildingId(Long buildingId);
    List<AlatPemadam> findByLocationFloorId(Long floorId);
    long countByStatus(com.siagaapar.model.alatpemadam.AparStatus status);
}
