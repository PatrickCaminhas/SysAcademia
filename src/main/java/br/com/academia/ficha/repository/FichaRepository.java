package br.com.academia.ficha.repository;

import br.com.academia.ficha.model.Ficha;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FichaRepository extends JpaRepository<Ficha, Long> {}