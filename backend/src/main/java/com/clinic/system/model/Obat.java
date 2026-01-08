package com.clinic.system.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "tabel_obat")
public class Obat extends EntitasDasar {

    private String name;
    private String category;
    private int stock;
    private BigDecimal price;
    private LocalDate expiryDate;

    // Derived property, not persisted but useful for logic
    public boolean isLowStock() {
        return stock < 50; // Threshold example
    }
}
