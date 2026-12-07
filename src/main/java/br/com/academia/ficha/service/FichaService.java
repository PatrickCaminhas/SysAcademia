package br.com.academia.ficha.service;

import br.com.academia.ficha.dto.CadastroFichaRequest;
import br.com.academia.ficha.model.ExercicioFicha;
import br.com.academia.ficha.model.Ficha;
import br.com.academia.ficha.model.Treino;
import br.com.academia.ficha.repository.ExercicioFichaRepository;
import br.com.academia.ficha.repository.ExercicioRepository;
import br.com.academia.ficha.repository.FichaRepository;
import br.com.academia.ficha.repository.TreinoRepository;
import br.com.academia.usuario.repository.UsuarioRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class FichaService {
    private final UsuarioRepository usuarios;
    private final FichaRepository fichas;
    private final TreinoRepository treinos;
    private final ExercicioRepository exercicios;
    private final ExercicioFichaRepository exerciciosFicha;

    public FichaService(
        UsuarioRepository usuarios,
        FichaRepository fichas,
        TreinoRepository treinos,
        ExercicioRepository exercicios,
        ExercicioFichaRepository exerciciosFicha
    ) {
        this.usuarios = usuarios;
        this.fichas = fichas;
        this.treinos = treinos;
        this.exercicios = exercicios;
        this.exerciciosFicha = exerciciosFicha;
    }

    @Transactional
    public Long cadastrar(String email, CadastroFichaRequest dados) {
        var usuario = usuarios.findByEmailIgnoreCase(email)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.UNAUTHORIZED, "Usuário da sessão não encontrado"));

        var ficha = fichas.save(new Ficha(usuario));

        for (var dadosTreino : dados.treinos()) {
            var treino = treinos.save(
                new Treino(ficha, dadosTreino.letra(), dadosTreino.tempoDescanso())
            );

            for (var item : dadosTreino.exercicios()) {
                var exercicio = exercicios.buscarDisponivel(item.exercicioId(), usuario)
                    .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Exercício indisponível para esta ficha: " + item.exercicioId()
                    ));

                exerciciosFicha.save(
                    new ExercicioFicha(treino, exercicio, item.serie(), item.repeticoes())
                );
            }
        }

        return ficha.getId();
    }
}