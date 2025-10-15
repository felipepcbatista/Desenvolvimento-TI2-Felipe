package com.duzepesqueiro.domain.aluguel.dto;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.duzepesqueiro.domain.aluguel.model.RentalItem;
import com.fasterxml.jackson.annotation.JsonFormat;

public class RentalItemDTO {
    private Long id;
    private String name;
    private String description;
    private Double hourlyPrice;
    private Integer available;
    private String image;
    private String fullDescription;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private List<LocalDate> unavailableDates = new ArrayList<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getHourlyPrice() {
        return hourlyPrice;
    }

    public void setHourlyPrice(Double hourlyPrice) {
        this.hourlyPrice = hourlyPrice;
    }

    public Integer getAvailable() {
        return available;
    }

    public void setAvailable(Integer available) {
        this.available = available;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getFullDescription() {
        return fullDescription;
    }

    public void setFullDescription(String fullDescription) {
        this.fullDescription = fullDescription;
    }

    public List<LocalDate> getUnavailableDates() {
        return unavailableDates;
    }

    public void setUnavailableDates(List<LocalDate> unavailableDates) {
        this.unavailableDates = unavailableDates;
    }

    public static RentalItemDTO fromEntity(RentalItem item) {
        RentalItemDTO dto = new RentalItemDTO();
        dto.setId(item.getId());
        dto.setName(item.getName());
        dto.setDescription(item.getDescription());
        dto.setHourlyPrice(item.getHourlyPrice());
        dto.setAvailable(item.getAvailable());
        dto.setImage(item.getImage());
        dto.setFullDescription(item.getFullDescription());
        if (item.getUnavailableDates() != null) {
            dto.setUnavailableDates(new ArrayList<>(item.getUnavailableDates()));
        }
        return dto;
    }
}

