package com.carlos.prEcomers.Domain.Entity;

import com.carlos.prEcomers.Domain.Enums.CartStatus;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "carritos")
public class CartEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "usuario_id")
    private UserEntity usuario;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private CartStatus estado;


    @OneToMany(
            mappedBy = "carrito",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<CartItemEntity> items = new ArrayList<>();
}
