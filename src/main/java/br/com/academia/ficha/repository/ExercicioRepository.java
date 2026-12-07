package br.com.academia.ficha.repository;

import br.com.academia.ficha.model.Exercicio;
import br.com.academia.usuario.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface ExercicioRepository extends JpaRepository<Exercicio, Long> {
    @Query("""
        select e from Exercicio e
        where e.id = :id
          and e.arquivadoEm is null
          and (e.usuarioDono is null or e.usuarioDono = :usuario)
        """)
    Optional<Exercicio> buscarDisponivel(
        @Param("id") Long id,
        @Param("usuario") Usuario usuario
    );
}