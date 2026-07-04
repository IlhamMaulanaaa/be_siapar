package com.siagaapar.service;

import com.siagaapar.model.EvacuationSimulation;
import com.siagaapar.repository.EvacuationSimulationRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EvacuationSimulationService {

    private final EvacuationSimulationRepository evacuationSimulationRepository;

    public EvacuationSimulationService(EvacuationSimulationRepository evacuationSimulationRepository) {
        this.evacuationSimulationRepository = evacuationSimulationRepository;
    }

    public List<EvacuationSimulation> getSimulations(String context) {
        if (context != null && !context.isEmpty()) {
            EvacuationSimulation.Context ctx = EvacuationSimulation.Context.valueOf(context.toUpperCase());
            return evacuationSimulationRepository.findByContextOrderByStepOrderAsc(ctx);
        }
        List<EvacuationSimulation> list = new ArrayList<>();
        for (EvacuationSimulation s : evacuationSimulationRepository.findAll()) {
            list.add(s);
        }
        return list;
    }
}
