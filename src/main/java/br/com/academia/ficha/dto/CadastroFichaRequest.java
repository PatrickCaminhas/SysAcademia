package br.com.academia.ficha.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.util.List;

public record CadastroFichaRequest(@NotEmpty List<@NotNull @Valid TreinoRequest> treinos) {

     public record TreinoRequest(
        @NotBlank @Size(max = 1) String letra,

        // O descanso é em segundos. Se omitido, fica null.
        @PositiveOrZero Integer tempoDescanso,

        @NotEmpty List<@NotNull @Valid ExercicioRequest> exercicios
    ) {}

    public record ExercicioRequest(
        @NotNull @Positive Long exercicioId,
        @NotNull @Positive Integer serie,
        @NotNull @Positive Integer repeticoes
    ) {}

}
