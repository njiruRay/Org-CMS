package com.aaymca.dto;

import java.util.List;

public class HomeResponse {

    private Long id;
    private String heroImage;
    private String visionImage;
    private List<HomeStatDto> stats;
    private List<HomePillarDto> pillars;

    public HomeResponse() {
    }

    public HomeResponse(Long id, String heroImage, String visionImage, List<HomeStatDto> stats, List<HomePillarDto> pillars) {
        this.id = id;
        this.heroImage = heroImage;
        this.visionImage = visionImage;
        this.stats = stats;
        this.pillars = pillars;
    }

    public Long getId() {
        return id;
    }

    public String getHeroImage() {
        return heroImage;
    }

    public String getVisionImage() {
        return visionImage;
    }

    public List<HomeStatDto> getStats() {
        return stats;
    }

    public List<HomePillarDto> getPillars() {
        return pillars;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setHeroImage(String heroImage) {
        this.heroImage = heroImage;
    }

    public void setVisionImage(String visionImage) {
        this.visionImage = visionImage;
    }

    public void setStats(List<HomeStatDto> stats) {
        this.stats = stats;
    }

    public void setPillars(List<HomePillarDto> pillars) {
        this.pillars = pillars;
    }
}