package br.com.academia.ficha.model;

import br.com.academia.usuario.model.Usuario;
import jakarta.persistence.*;

@Entity
@Table(name = "ficha")

public class Ficha {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private boolean estado = true;

     // Muitas fichas podem pertencer ao mesmo usuário.
    // A coluna usuario_id guarda o ID desse usuário.
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    protected Ficha() {}

    public Ficha(Usuario usuario) {
        this.usuario = usuario;
    }

    public Long getId() {
        return id;
    }

}
