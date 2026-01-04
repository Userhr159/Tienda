package com.carlos.prEcomers.Domain.Entity;

import com.carlos.prEcomers.Domain.Enums.OrderStatus;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "ordenes")
public class OrderEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private UserEntity usuario;

    private BigDecimal total;

    @Enumerated(EnumType.STRING)
    private OrderStatus estado;

    @OneToMany(
            mappedBy = "orden",
            cascade = CascadeType.ALL
    )
    private List<OrderItemEntity> items = new ArrayList<>();
}
