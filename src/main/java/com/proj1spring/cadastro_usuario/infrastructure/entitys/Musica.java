package com.proj1spring.cadastro_usuario.infrastructure.entitys;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "musica")
@Entity
public class Musica {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @Column(name = "titulo", nullable = false, unique = true)
    private String titulo;

    @Column(name = "artista", nullable = false)
    private String artista;

    @Column(name = "genero")
    private String genero;
}
