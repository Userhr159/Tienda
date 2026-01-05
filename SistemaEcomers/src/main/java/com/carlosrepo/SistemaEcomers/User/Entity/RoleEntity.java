package com.carlosrepo.SistemaEcomers.User.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "roles")
@Setter
@Getter
@Data
@NoArgsConstructor
@AllArgsConstructor

public class RoleEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String nombre; // ROLE_USER, ROLE_ADMIN

    // getters y setters
}
