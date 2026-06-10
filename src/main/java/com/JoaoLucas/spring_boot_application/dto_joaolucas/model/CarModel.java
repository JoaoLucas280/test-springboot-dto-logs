package com.JoaoLucas.spring_boot_application.dto_joaolucas.model;

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "tb_car")
public class CarModel implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 80)
    private String model;
    @Column(name = "fabrication_year",  nullable = false,  length = 20)
    private String fabricationYear;
    @Column(length = 20, nullable = false)
    private String color;

    public CarModel() {
    }

    public CarModel(String model, String fabricationYear, String color) {
        this.model = model;
        this.fabricationYear = fabricationYear;
        this.color = color;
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

    public String getFabricationYear() {
        return fabricationYear;
    }

    public void setFabricationYear(String fabricationYear) {
        this.fabricationYear = fabricationYear;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof CarModel carModel)) return false;
        return Objects.equals(getId(), carModel.getId()) && Objects.equals(getModel(), carModel.getModel()) && Objects.equals(getFabricationYear(), carModel.getFabricationYear()) && Objects.equals(getColor(), carModel.getColor());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getModel(), getFabricationYear(), getColor());
    }
}
