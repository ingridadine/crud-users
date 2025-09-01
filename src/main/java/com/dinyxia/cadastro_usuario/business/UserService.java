package com.dinyxia.cadastro_usuario.business;

import com.dinyxia.cadastro_usuario.infrastructure.entities.User;
import com.dinyxia.cadastro_usuario.infrastructure.repositories.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public void saveUser(User user){
        repository.saveAndFlush(user);
    }
}
