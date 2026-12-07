package br.com.academia.ficha.repository;

import br.com.academia.ficha.model.Treino;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TreinoRepository extends JpaRepository<Treino, Long> {}