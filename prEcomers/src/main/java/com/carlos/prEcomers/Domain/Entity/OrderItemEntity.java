package com.carlos.prEcomers.Domain.Entity;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "orden_items")
public class OrderItemEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "orden_id")
    private OrderEntity orden;

    @ManyToOne
    @JoinColumn(name = "producto_id")
    private ProductEntity producto;

    private Integer cantidad;

    @Column(precision = 10, scale = 2)
    private BigDecimal precioUnitario;

}
