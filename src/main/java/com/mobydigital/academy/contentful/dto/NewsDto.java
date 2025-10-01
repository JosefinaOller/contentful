package com.mobydigital.academy.contentful.dto;

public class NewsDto {

    private String title;
    private boolean active;
    private String imageURL;
    private String entryId;

    public NewsDto() {
    }

    public NewsDto(String title, boolean active, String imageURL, String entryId) {
        this.title = title;
        this.active = active;
        this.imageURL = imageURL;
        this.entryId = entryId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public String getImageURL() {
        return imageURL;
    }

    public void setImageURL(String imageURL) {
        this.imageURL = imageURL;
    }

    public String getEntryId() {
        return entryId;
    }

    public void setEntryId(String entryId) {
        this.entryId = entryId;
    }
}
