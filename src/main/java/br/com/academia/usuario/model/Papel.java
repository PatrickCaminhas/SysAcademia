package br.com.academia.usuario.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "usuario_papeis")
public class Papel {
    public static final String CODIGO_ALUNO = "1";
    public static final String CODIGO_INSTRUTOR = "2";

    @Id
    @JdbcTypeCode(SqlTypes.CHAR)
    @Column(length = 1)
    private String codigo;

    @Column(nullable = false, unique = true, length = 30)
    private String nome;

    protected Papel() {}

    public String getNome() { return nome; }
}
