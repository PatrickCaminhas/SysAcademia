package br.com.academia.ficha.model;

import jakarta.persistence.*;

@Entity
@Table(name = "treino")
public class Treino {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 1)
    private String letra;

    @Column(name = "tempo_descanso")
    private Integer tempoDescanso;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "ficha_id", nullable = false)
    private Ficha ficha;

    protected Treino() {
    }

    public Treino(Ficha ficha, String letra, Integer tempoDescanso) {
        this.ficha = ficha;
        this.letra = letra;
        this.tempoDescanso = tempoDescanso;
    }
}
