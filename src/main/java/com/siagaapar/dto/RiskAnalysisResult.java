package com.siagaapar.dto;

public class RiskAnalysisResult {

    private String buildingName;
    private int score;
    private String riskLevel;
    private int totalApar;
    private int damagedOrExpiredCount;
    private int nearExpiredCount;
    private long pendingReportsCount;
    private String recommendation;

    public RiskAnalysisResult() {}

    public RiskAnalysisResult(String buildingName, int score, String riskLevel,
                              int totalApar, int damagedOrExpiredCount,
                              int nearExpiredCount, long pendingReportsCount,
                              String recommendation) {
        this.buildingName = buildingName;
        this.score = score;
        this.riskLevel = riskLevel;
        this.totalApar = totalApar;
        this.damagedOrExpiredCount = damagedOrExpiredCount;
        this.nearExpiredCount = nearExpiredCount;
        this.pendingReportsCount = pendingReportsCount;
        this.recommendation = recommendation;
    }

    public String getBuildingName() { return buildingName; }
    public void setBuildingName(String buildingName) { this.buildingName = buildingName; }
    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }
    public String getRiskLevel() { return riskLevel; }
    public void setRiskLevel(String riskLevel) { this.riskLevel = riskLevel; }
    public int getTotalApar() { return totalApar; }
    public void setTotalApar(int totalApar) { this.totalApar = totalApar; }
    public int getDamagedOrExpiredCount() { return damagedOrExpiredCount; }
    public void setDamagedOrExpiredCount(int damagedOrExpiredCount) { this.damagedOrExpiredCount = damagedOrExpiredCount; }
    public int getNearExpiredCount() { return nearExpiredCount; }
    public void setNearExpiredCount(int nearExpiredCount) { this.nearExpiredCount = nearExpiredCount; }
    public long getPendingReportsCount() { return pendingReportsCount; }
    public void setPendingReportsCount(long pendingReportsCount) { this.pendingReportsCount = pendingReportsCount; }
    public String getRecommendation() { return recommendation; }
    public void setRecommendation(String recommendation) { this.recommendation = recommendation; }
}
