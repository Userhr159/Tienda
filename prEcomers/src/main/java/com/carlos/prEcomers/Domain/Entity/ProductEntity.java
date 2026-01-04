package com.carlos.prEcomers.Domain.Entity;


import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "productos")
public class ProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String descripcion;
    @Column(precision = 10, scale = 2)
    private BigDecimal precio;

    private Integer stock;
    private Boolean activo;
}
