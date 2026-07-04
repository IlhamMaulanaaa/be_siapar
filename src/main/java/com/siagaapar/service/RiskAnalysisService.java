package com.siagaapar.service;

import com.siagaapar.dto.RiskAnalysisResult;
import com.siagaapar.model.Building;
import com.siagaapar.model.DamageReport;
import com.siagaapar.model.alatpemadam.AlatPemadam;
import com.siagaapar.model.alatpemadam.AparCO2;
import com.siagaapar.model.alatpemadam.AparPowder;
import com.siagaapar.model.alatpemadam.AparStatus;
import com.siagaapar.repository.BuildingRepository;
import com.siagaapar.repository.DamageReportRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class RiskAnalysisService {

    private final BuildingRepository buildingRepository;
    private final AparService aparService;
    private final DamageReportRepository damageReportRepository;
    private final RestTemplate restTemplate;

    @Value("${app.groq.api-key}")
    private String groqApiKey;

    @Value("${app.groq.model:mixtral-8x7b-32768}")
    private String groqModel;

    public RiskAnalysisService(BuildingRepository buildingRepository,
                               AparService aparService,
                               DamageReportRepository damageReportRepository,
                               RestTemplate restTemplate) {
        this.buildingRepository = buildingRepository;
        this.aparService = aparService;
        this.damageReportRepository = damageReportRepository;
        this.restTemplate = restTemplate;
    }

    public List<RiskAnalysisResult> analyzeAllBuildings() {
        List<Building> buildings = buildingRepository.findAll();
        List<RiskAnalysisResult> results = new ArrayList<>();

        for (int i = 0; i < buildings.size(); i++) {
            Building building = buildings.get(i);
            List<AlatPemadam> apars = aparService.getAparsByBuilding(building.getId());
            RiskAnalysisResult result = analyzeBuilding(building.getName(), apars);
            results.add(result);
        }

        return results;
    }

    public RiskAnalysisResult analyzeBuilding(String buildingName, List<AlatPemadam> apars) {
        int totalApar = 0;
        int damagedOrExpiredCount = 0;
        int nearExpiredCount = 0;
        int overdueInspectionCount = 0;
        int totalScore = 0;
        LocalDate now = LocalDate.now();

        for (int i = 0; i < apars.size(); i++) {
            AlatPemadam apar = apars.get(i);
            totalApar++;

            String status = determineStatus(apar);

            switch (status) {
                case "damaged" -> {
                    damagedOrExpiredCount++;
                    totalScore += 30;
                }
                case "expired" -> {
                    damagedOrExpiredCount++;
                    totalScore += 25;
                }
                case "near_expired" -> {
                    nearExpiredCount++;
                    totalScore += 15;
                }
                case "overdue_inspection" -> {
                    overdueInspectionCount++;
                    totalScore += 10;
                }
            }
        }

        long pendingReports = damageReportRepository.countByStatus(DamageReport.ReportStatus.PENDING);
        totalScore += (int) (pendingReports * 5);

        if (totalScore > 100) {
            totalScore = 100;
        }

        String riskLevel;
        if (totalScore <= 30) {
            riskLevel = "Rendah";
        } else if (totalScore <= 60) {
            riskLevel = "Sedang";
        } else {
            riskLevel = "Tinggi";
        }

        String recommendation = generateRecommendationWithAI(
            buildingName, totalScore, riskLevel, totalApar,
            damagedOrExpiredCount, nearExpiredCount,
            overdueInspectionCount, pendingReports
        );

        return new RiskAnalysisResult(
            buildingName, totalScore, riskLevel, totalApar,
            damagedOrExpiredCount, nearExpiredCount, pendingReports, recommendation
        );
    }

    private String determineStatus(AlatPemadam apar) {
        LocalDate now = LocalDate.now();

        if (apar.getStatus() == AparStatus.DAMAGED) {
            return "damaged";
        }

        if (apar.getExpiredDate() != null && apar.getExpiredDate().isBefore(now)) {
            return "expired";
        }

        if (apar.getExpiredDate() != null) {
            long monthsUntilExpiry = ChronoUnit.MONTHS.between(now, apar.getExpiredDate());
            if (monthsUntilExpiry <= 3) {
                return "near_expired";
            }
        }

        if (apar.getLastInspectedAt() != null) {
            long monthsSinceInspection = ChronoUnit.MONTHS.between(apar.getLastInspectedAt(), now);
            if (monthsSinceInspection > 6) {
                return "overdue_inspection";
            }
        } else {
            return "overdue_inspection";
        }

        return "active";
    }

    private String generateRecommendationWithAI(String buildingName, int score,
                                                 String riskLevel, int totalApar,
                                                 int damagedOrExpired, int nearExpired,
                                                 int overdueInspection, long pendingReports) {
        if (groqApiKey == null || groqApiKey.isBlank()) {
            return generateFallbackRecommendation(riskLevel, damagedOrExpired,
                                                   nearExpired, pendingReports, totalApar);
        }
        try {
            String prompt = buildPrompt(buildingName, score, riskLevel, totalApar,
                                        damagedOrExpired, nearExpired,
                                        overdueInspection, pendingReports);
            return callGroqApi(prompt);
        } catch (Exception e) {
            return generateFallbackRecommendation(riskLevel, damagedOrExpired,
                                                   nearExpired, pendingReports, totalApar);
        }
    }

    private String buildPrompt(String buildingName, int score, String riskLevel,
                                int totalApar, int damagedOrExpired, int nearExpired,
                                int overdueInspection, long pendingReports) {
        return """
Kamu adalah analis keselamatan kebakaran. Berikan analisis singkat (3-4 kalimat)
dan rekomendasi tindakan prioritas. Bahasa Indonesia, praktis, tidak bertele-tele.

Data Gedung: %s
Skor Risiko: %d/100 (%s)
- Total APAR: %d
- APAR rusak/expired: %d
- APAR mendekati kadaluarsa: %d
- APAR belum diinspeksi >6 bulan: %d
- Laporan kerusakan menunggu: %d
"""
            .formatted(buildingName, score, riskLevel, totalApar,
                       damagedOrExpired, nearExpired, overdueInspection, pendingReports);
    }

    private String callGroqApi(String prompt) {
        Map<String, Object> requestBody = Map.of(
            "model", groqModel,
            "messages", new Object[]{
                Map.of("role", "user", "content", prompt)
            },
            "max_tokens", 300,
            "temperature", 0.3
        );

        Map<String, Object> response = restTemplate.postForObject(
            "https://api.groq.com/openai/v1/chat/completions",
            new org.springframework.http.HttpEntity<>(requestBody, createHeaders()),
            Map.class
        );

        if (response != null && response.containsKey("choices")) {
            List<Map<String, Object>> choices = (List<Map<String, Object>>) response.get("choices");
            if (choices != null && !choices.isEmpty()) {
                Map<String, Object> message = (Map<String, Object>) choices.get(0).get("message");
                return (String) message.get("content");
            }
        }

        throw new RuntimeException("Groq API returned empty response");
    }

    private org.springframework.http.HttpHeaders createHeaders() {
        org.springframework.http.HttpHeaders headers = new org.springframework.http.HttpHeaders();
        headers.setBearerAuth(groqApiKey);
        headers.setContentType(org.springframework.http.MediaType.APPLICATION_JSON);
        return headers;
    }

    private String generateFallbackRecommendation(String riskLevel, int damagedCount,
                                                   int nearExpiredCount, long pendingReports,
                                                   int totalApar) {
        StringBuilder sb = new StringBuilder();

        if ("Tinggi".equals(riskLevel)) {
            sb.append("Risiko kebakaran TINGGI. Segera lakukan tindakan: ");
            if (damagedCount > 0) {
                sb.append(damagedCount).append(" APAR rusak/expired perlu segera diganti. ");
            }
            if (nearExpiredCount > 0) {
                sb.append(nearExpiredCount).append(" APAR mendekati kadaluarsa. ");
            }
            if (pendingReports > 0) {
                sb.append(pendingReports).append(" laporan kerusakan menunggu tindakan. ");
            }
        } else if ("Sedang".equals(riskLevel)) {
            sb.append("Risiko kebakaran SEDANG. ");
            if (nearExpiredCount > 0) {
                sb.append(nearExpiredCount).append(" APAR akan kadaluarsa, jadwalkan penggantian. ");
            }
            if (pendingReports > 0) {
                sb.append("Tindak lanjuti ").append(pendingReports).append(" laporan kerusakan. ");
            }
        } else {
            sb.append("Risiko kebakaran RENDAH. Pertahankan jadwal inspeksi rutin.");
        }

        return sb.toString();
    }

    public List<String> demonstratePolymorphism() {
        List<AlatPemadam> aparList = new ArrayList<>(aparService.getAllApars());
        List<String> instructions = new ArrayList<>();

        for (int i = 0; i < aparList.size(); i++) {
            AlatPemadam apar = aparList.get(i);
            String typeInfo;
            if (apar instanceof AparPowder) {
                typeInfo = "APAR Powder (kapasitas: " + ((AparPowder) apar).getCapacityKg() + " kg)";
            } else if (apar instanceof AparCO2) {
                typeInfo = "APAR CO2";
            } else {
                typeInfo = "APAR Lainnya";
            }
            instructions.add(typeInfo + ":\n" + apar.getInstruksiPenggunaan());
        }

        return instructions;
    }
}
