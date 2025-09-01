package com.dinyxia.cadastro_usuario.infrastructure.repositories;

import com.dinyxia.cadastro_usuario.infrastructure.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Integer> {
}
