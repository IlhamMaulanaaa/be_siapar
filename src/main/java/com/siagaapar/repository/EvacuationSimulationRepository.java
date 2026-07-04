package com.siagaapar.repository;

import com.siagaapar.model.EvacuationSimulation;
import java.util.List;

public interface EvacuationSimulationRepository extends BaseRepository<EvacuationSimulation, Long> {
    List<EvacuationSimulation> findByContextOrderByStepOrderAsc(EvacuationSimulation.Context context);
}
