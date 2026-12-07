package br.com.academia.ficha.model;

import jakarta.persistence.*;

@Entity
@Table(name = "exercicio_ficha")
public class ExercicioFicha {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "treino_id", nullable = false)
    private Treino treino;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "exercicio_id", nullable = false)
    private Exercicio exercicio;

    @Column(nullable = false)
    private int serie;

    @Column(nullable = false)
    private int repeticoes;

    protected ExercicioFicha() {}

    public ExercicioFicha(Treino treino, Exercicio exercicio, int serie, int repeticoes) {
        this.treino = treino;
        this.exercicio = exercicio;
        this.serie = serie;
        this.repeticoes = repeticoes;
    }
}