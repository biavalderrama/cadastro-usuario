package com.proj1spring.cadastro_usuario.business;

import com.proj1spring.cadastro_usuario.infrastructure.entitys.Musica;
import com.proj1spring.cadastro_usuario.infrastructure.repository.MusicaRepository;
import org.springframework.stereotype.Service;

@Service
public class MusicaService {

    private final MusicaRepository repository;

    public MusicaService(MusicaRepository repository) {
        this.repository = repository;
    }

    public void salvarMusica(Musica musica) {
        repository.saveAndFlush(musica);
    }

    public Musica buscarMusicaPorTitulo(String titulo) {
        return repository.findByTitulo(titulo).orElseThrow(
                () -> new RuntimeException("Título não encontrado")
        );
    }

    public void deletarMusicaPorTitulo(String titulo) {
        repository.deleteByTitulo(titulo);
    }

    public void atualizarMusicaPorId(Integer id, Musica musica) {
        Musica musicaEntity = repository.findById(id).orElseThrow(() ->
                new RuntimeException("Música não encontrada"));

        Musica musicaAtualizada = Musica.builder()
                .id(musicaEntity.getId())
                .titulo(musica.getTitulo() != null ? musica.getTitulo() : musicaEntity.getTitulo())
                .artista(musica.getArtista() != null ? musica.getArtista() : musicaEntity.getArtista())
                .genero(musica.getGenero() != null ? musica.getGenero() : musicaEntity.getGenero())
                .build();

        repository.saveAndFlush(musicaAtualizada);
    }
}
