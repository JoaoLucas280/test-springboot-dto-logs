package com.JoaoLucas.spring_boot_application.dto_joaolucas.datadto;

import java.io.Serializable;
import java.util.Objects;


public class CarModelDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long id;
    private String model;

    private String fabricationYear;

    private String color;

    public CarModelDTO() {
    }

    public CarModelDTO(String model, String fabricationYear, String color) {
        this.model = model;
        this.fabricationYear = fabricationYear;
        this.color = color;
    }

    public String getFabricationYear() {
        return fabricationYear;
    }

    public void setFabricationYear(String fabricationYear) {
        this.fabricationYear = fabricationYear;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof CarModelDTO carModel)) return false;
        return Objects.equals(getId(), carModel.getId()) && Objects.equals(getModel(), carModel.getModel())&& Objects.equals(getColor(), carModel.getColor());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getModel(), getColor());
    }
}
