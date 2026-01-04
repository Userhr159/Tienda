package com.carlos.prEcomers.Domain.Entity;


import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "carrito_items")
public class CartItemEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(
            name = "carrito_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_carrito_item_carrito")
    )
    private CartEntity carrito;


    @ManyToOne(optional = false)
    @JoinColumn(
            name = "producto_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_carrito_item_producto")
    )
    private ProductEntity producto;

    @Column(nullable = false)
    private Integer cantidad;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal precioUnitario;
}
