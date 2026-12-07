package br.com.academia.ficha.repository;

import java.util.List;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

@Repository
public class CatalogoFichaRepository {
    private final JdbcClient jdbc;

    public CatalogoFichaRepository(JdbcClient jdbc) {
        this.jdbc = jdbc;
    }

    public List<Opcao> listarCategorias() {
        return jdbc.sql("select id, nome from categoria order by nome, id")
            .query(Opcao.class)
            .list();
    }

    public List<Opcao> listarExercicios(long categoriaId, String email) {
        return jdbc.sql("""
            select e.id, e.nome
            from exercicios e
            join exercicios_categorias ec on ec.exercicio_id = e.id
            where ec.categoria_id = :categoriaId
              and e.arquivado_em is null
              and (e.usuario_dono_id is null or exists (
                  select 1 from usuarios u
                  where u.id = e.usuario_dono_id and lower(u.email) = lower(:email)
              ))
            order by e.nome, e.id
            """)
            .param("categoriaId", categoriaId)
            .param("email", email)
            .query(Opcao.class)
            .list();
    }

    public record Opcao(long id, String nome) {}
}
