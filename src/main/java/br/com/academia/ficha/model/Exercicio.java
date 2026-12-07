package br.com.academia.ficha.model;

import br.com.academia.usuario.model.Usuario;
import jakarta.persistence.*;

import java.time.OffsetDateTime;

@Entity
@Table(name = "exercicios")
public class Exercicio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_dono_id")
    private Usuario usuarioDono;

    @Column(name = "arquivado_em")
    private OffsetDateTime arquivadoEm;

    protected Exercicio() {}
}