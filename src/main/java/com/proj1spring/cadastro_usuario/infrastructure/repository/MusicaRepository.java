package com.proj1spring.cadastro_usuario.infrastructure.repository;

import com.proj1spring.cadastro_usuario.infrastructure.entitys.Musica;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MusicaRepository extends JpaRepository<Musica, Integer> {

    Optional<Musica> findByTitulo(String titulo);

    @Transactional
    void deleteByTitulo(String titulo);
}
