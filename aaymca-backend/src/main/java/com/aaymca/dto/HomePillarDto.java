package com.aaymca.dto;

public class HomePillarDto {

    private Long id;
    private String icon;
    private String title;
    private String text;
    private String image;
    private String link;
    private Integer displayOrder;

    public HomePillarDto() {
    }

    public HomePillarDto(Long id, String icon, String title, String text, String image, String link, Integer displayOrder) {
        this.id = id;
        this.icon = icon;
        this.title = title;
        this.text = text;
        this.image = image;
        this.link = link;
        this.displayOrder = displayOrder;
    }

    public Long getId() {
        return id;
    }

    public String getIcon() {
        return icon;
    }

    public String getTitle() {
        return title;
    }

    public String getText() {
        return text;
    }

    public String getImage() {
        return image;
    }

    public String getLink() {
        return link;
    }

    public Integer getDisplayOrder() {
        return displayOrder;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setText(String text) {
        this.text = text;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public void setLink(String link) {
        this.link = link;
    }

    public void setDisplayOrder(Integer displayOrder) {
        this.displayOrder = displayOrder;
    }
}