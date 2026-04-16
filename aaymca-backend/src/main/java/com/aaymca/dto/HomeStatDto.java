package com.aaymca.dto;

public class HomeStatDto {

    private Long id;
    private String numberText;
    private String label;
    private String style;
    private Integer displayOrder;

    public HomeStatDto() {
    }

    public HomeStatDto(Long id, String numberText, String label, String style, Integer displayOrder) {
        this.id = id;
        this.numberText = numberText;
        this.label = label;
        this.style = style;
        this.displayOrder = displayOrder;
    }

    public Long getId() {
        return id;
    }

    public String getNumberText() {
        return numberText;
    }

    public String getLabel() {
        return label;
    }

    public String getStyle() {
        return style;
    }

    public Integer getDisplayOrder() {
        return displayOrder;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNumberText(String numberText) {
        this.numberText = numberText;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public void setStyle(String style) {
        this.style = style;
    }

    public void setDisplayOrder(Integer displayOrder) {
        this.displayOrder = displayOrder;
    }
}