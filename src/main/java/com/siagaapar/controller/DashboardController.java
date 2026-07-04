package com.siagaapar.controller;

import com.siagaapar.dto.ApiResponse;
import com.siagaapar.dto.DashboardSummary;
import com.siagaapar.dto.RiskAnalysisResult;
import com.siagaapar.service.DashboardService;
import com.siagaapar.service.RiskAnalysisService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final DashboardService dashboardService;
    private final RiskAnalysisService riskAnalysisService;

    public DashboardController(DashboardService dashboardService,
                               RiskAnalysisService riskAnalysisService) {
        this.dashboardService = dashboardService;
        this.riskAnalysisService = riskAnalysisService;
    }

    @GetMapping("/summary")
    public ResponseEntity<ApiResponse<DashboardSummary>> getSummary() {
        DashboardSummary summary = dashboardService.getSummary();
        return ResponseEntity.ok(ApiResponse.success(summary));
    }

    @GetMapping("/risk-analysis")
    public ResponseEntity<ApiResponse<List<RiskAnalysisResult>>> getRiskAnalysis() {
        List<RiskAnalysisResult> results = riskAnalysisService.analyzeAllBuildings();
        return ResponseEntity.ok(ApiResponse.success(results));
    }
}
