package com.aaymca.model;

import jakarta.persistence.*;

@Entity
@Table(name = "home_page")
public class HomePage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "hero_image")
    private String heroImage;

    @Column(name = "vision_image")
    private String visionImage;

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public String getHeroImage() {
        return heroImage;
    }

    public void setHeroImage(String heroImage) {
        this.heroImage = heroImage;
    }

    public String getVisionImage() {
        return visionImage;
    }

    public void setVisionImage(String visionImage) {
        this.visionImage = visionImage;
    }
}