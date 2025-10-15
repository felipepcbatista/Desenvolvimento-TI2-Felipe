package com.duzepesqueiro.domain.vendas.dto;

import java.math.BigDecimal;

public class CustomerSegmentDTO {
    private String segmentName;
    private Long customerCount;
    private BigDecimal totalRevenue;

    public CustomerSegmentDTO() {
    }

    public CustomerSegmentDTO(String segmentName, Long customerCount, BigDecimal totalRevenue) {
        this.segmentName = segmentName;
        this.customerCount = customerCount;
        this.totalRevenue = totalRevenue;
    }

    public String getSegmentName() {
        return segmentName;
    }

    public void setSegmentName(String segmentName) {
        this.segmentName = segmentName;
    }

    public Long getCustomerCount() {
        return customerCount;
    }

    public void setCustomerCount(Long customerCount) {
        this.customerCount = customerCount;
    }

    public BigDecimal getTotalRevenue() {
        return totalRevenue;
    }

    public void setTotalRevenue(BigDecimal totalRevenue) {
        this.totalRevenue = totalRevenue;
    }
}
