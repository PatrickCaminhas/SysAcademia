package br.com.academia.usuario.repository;

import br.com.academia.usuario.model.Papel;
import java.util.Optional;
import org.springframework.data.repository.Repository;

public interface PapelRepository extends Repository<Papel, String> {
    Optional<Papel> findById(String codigo);
}
