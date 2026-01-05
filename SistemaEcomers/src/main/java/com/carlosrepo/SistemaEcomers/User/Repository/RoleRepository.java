package com.carlosrepo.SistemaEcomers.User.Repository;

import com.carlosrepo.SistemaEcomers.User.Entity.RoleEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<RoleEntity, Long> {
    Optional<RoleEntity> findByNombre(String nombre);
}
