package com.duzepesqueiro.domain.overview.dto;

import java.math.BigDecimal;

public class CategoryPerformanceDTO {
    private String categoryName;
    private BigDecimal totalRevenue;
    private Double percentageOfTotal;

    public CategoryPerformanceDTO() {
    }

    public CategoryPerformanceDTO(String categoryName, BigDecimal totalRevenue, Double percentageOfTotal) {
        this.categoryName = categoryName;
        this.totalRevenue = totalRevenue;
        this.percentageOfTotal = percentageOfTotal;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public BigDecimal getTotalRevenue() {
        return totalRevenue;
    }

    public Double getPercentageOfTotal() {
        return percentageOfTotal;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public void setTotalRevenue(BigDecimal totalRevenue) {
        this.totalRevenue = totalRevenue;
    }

    public void setPercentageOfTotal(Double percentageOfTotal) {
        this.percentageOfTotal = percentageOfTotal;
    }
}
