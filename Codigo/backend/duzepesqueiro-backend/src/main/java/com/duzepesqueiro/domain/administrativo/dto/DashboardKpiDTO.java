package com.duzepesqueiro.domain.administrativo.dto;

public class DashboardKpiDTO {
    private String label; // ex: "Total Inventory Value"
    private String value; // ex: "R$ 847.250,00"
    private Double change; // ex: 12.5 (pode ser null por enquanto)

    public DashboardKpiDTO() {
    }

    public DashboardKpiDTO(String label, String value, Double change) {
        this.label = label;
        this.value = value;
        this.change = change;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public Double getChange() {
        return change;
    }

    public void setChange(Double change) {
        this.change = change;
    }
}
