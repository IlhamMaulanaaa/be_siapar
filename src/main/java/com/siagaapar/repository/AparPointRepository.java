package com.siagaapar.repository;

import com.siagaapar.model.AparPoint;
import java.util.List;

public interface AparPointRepository extends BaseRepository<AparPoint, Long> {
    List<AparPoint> findByFloorId(Long floorId);
}
