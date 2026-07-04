package com.siagaapar.repository;

import com.siagaapar.model.Floor;
import java.util.List;

public interface FloorRepository extends BaseRepository<Floor, Long> {
    List<Floor> findByBuildingId(Long buildingId);
}
