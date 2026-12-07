package br.com.academia.ficha.repository;

import br.com.academia.ficha.model.ExercicioFicha;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExercicioFichaRepository extends JpaRepository<ExercicioFicha, Long> {}