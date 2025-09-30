package com.proj1spring.cadastro_usuario.controller;

import com.proj1spring.cadastro_usuario.business.MusicaService;
import com.proj1spring.cadastro_usuario.infrastructure.entitys.Musica;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/musicas")
@RequiredArgsConstructor
public class MusicaController {

    private final MusicaService musicaService;

    @PostMapping
    public ResponseEntity<Void> salvarMusica(@RequestBody Musica musica) {
        musicaService.salvarMusica(musica);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<Musica> buscarMusicaPorTitulo(@RequestParam String titulo) {
        return ResponseEntity.ok(musicaService.buscarMusicaPorTitulo(titulo));
    }

    @DeleteMapping
    public ResponseEntity<Void> deletarMusicaPorTitulo(@RequestParam String titulo) {
        musicaService.deletarMusicaPorTitulo(titulo);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> atualizarMusicaPorId(
            @PathVariable Integer id,
            @RequestBody Musica musica
    ) {
        musicaService.atualizarMusicaPorId(id, musica);
        return ResponseEntity.ok().build();
    }
}
