package com.siagaapar.controller;

import com.siagaapar.dto.ApiResponse;
import com.siagaapar.model.EvacuationSimulation;
import com.siagaapar.service.EvacuationSimulationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/evacuation-simulations")
public class EvacuationSimulationController {

    private final EvacuationSimulationService evacuationSimulationService;

    public EvacuationSimulationController(EvacuationSimulationService evacuationSimulationService) {
        this.evacuationSimulationService = evacuationSimulationService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<EvacuationSimulation>>> getSimulations(
            @RequestParam(required = false) String context) {
        List<EvacuationSimulation> simulations = evacuationSimulationService.getSimulations(context);
        return ResponseEntity.ok(ApiResponse.success(simulations));
    }
}
