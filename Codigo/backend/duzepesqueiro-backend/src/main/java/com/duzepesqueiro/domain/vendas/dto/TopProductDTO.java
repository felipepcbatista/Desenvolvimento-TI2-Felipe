package com.duzepesqueiro.domain.vendas.dto;

import java.math.BigDecimal;

public class TopProductDTO {
    private String productName;
    private BigDecimal totalRevenue;
    private Long quantitySold;

    public TopProductDTO() {
    }

    // Construtor usado pela projeção JPQL
    public TopProductDTO(String productName, BigDecimal totalRevenue, Long quantitySold) {
        this.productName = productName;
        this.totalRevenue = totalRevenue;
        this.quantitySold = quantitySold;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public BigDecimal getTotalRevenue() {
        return totalRevenue;
    }

    public void setTotalRevenue(BigDecimal totalRevenue) {
        this.totalRevenue = totalRevenue;
    }

    public Long getQuantitySold() {
        return quantitySold;
    }

    public void setQuantitySold(Long quantitySold) {
        this.quantitySold = quantitySold;
    }
}
