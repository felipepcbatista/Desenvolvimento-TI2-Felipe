package com.duzepesqueiro.domain.administrativo.dto;

public class HeatmapItemDTO {

    private String category;
    private String location;
    private Long totalItems;
    private Long itemsBelowThreshold;
    private String status; // "GOOD", "LOW", "CRITICAL"

    public HeatmapItemDTO() {
    }

    // Construtor usado pela projeção JPQL
    public HeatmapItemDTO(String category, String location, Long totalItems, Long itemsBelowThreshold) {
        this.category = category;
        this.location = location;
        this.totalItems = totalItems;
        this.itemsBelowThreshold = itemsBelowThreshold;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Long getTotalItems() {
        return totalItems;
    }

    public void setTotalItems(Long totalItems) {
        this.totalItems = totalItems;
    }

    public Long getItemsBelowThreshold() {
        return itemsBelowThreshold;
    }

    public void setItemsBelowThreshold(Long itemsBelowThreshold) {
        this.itemsBelowThreshold = itemsBelowThreshold;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
