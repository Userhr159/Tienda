package com.carlosrepo.SistemaEcomers.User.Repository;

import com.carlosrepo.SistemaEcomers.User.Entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
    boolean existsByEmail(String email);
}
