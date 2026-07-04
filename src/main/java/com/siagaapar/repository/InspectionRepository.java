package com.siagaapar.repository;

import com.siagaapar.model.Inspection;
import java.util.List;

public interface InspectionRepository extends BaseRepository<Inspection, Long> {
    List<Inspection> findByAparIdOrderByInspectedAtDesc(Long aparId);
    long count();
}
