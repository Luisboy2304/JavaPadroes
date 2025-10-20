package com.javaluis.cadastro_usuario.infrastructure.repository;

import com.javaluis.cadastro_usuario.infrastructure.entity.usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

public interface usuarioRepository extends JpaRepository<usuario,Integer> {

    Optional<usuario> findByEmail(String email );

    // nao pode deletar se der erro ai usamos transation
    @Transactional
    void deleteByEmail(String email);
}
