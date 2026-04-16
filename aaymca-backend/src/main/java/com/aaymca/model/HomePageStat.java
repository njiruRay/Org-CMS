package com.aaymca.model;

import jakarta.persistence.*;

@Entity
@Table(name = "home_page_stat")
public class HomePageStat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "home_page_id")
    private Long homePageId;

    @Column(name = "number_text")
    private String numberText;

    @Column(name = "label")
    private String label;

    @Column(name = "style")
    private String style;

    @Column(name = "display_order")
    private Integer displayOrder;

    public Long getId() {
        return id;
    }

    public Long getHomePageId() {
        return homePageId;
    }

    public void setHomePageId(Long homePageId) {
        this.homePageId = homePageId;
    }

    public String getNumberText() {
        return numberText;
    }

    public void setNumberText(String numberText) {
        this.numberText = numberText;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getStyle() {
        return style;
    }

    public void setStyle(String style) {
        this.style = style;
    }

    public Integer getDisplayOrder() {
        return displayOrder;
    }

    public void setDisplayOrder(Integer displayOrder) {
        this.displayOrder = displayOrder;
    }
}