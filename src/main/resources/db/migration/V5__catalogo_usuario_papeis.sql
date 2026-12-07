ALTER TABLE usuarios ADD COLUMN papel_codigo CHAR(1);
ALTER TABLE usuario_papeis RENAME TO usuario_papeis_legado;

DO $$
BEGIN
  IF EXISTS (
    SELECT 1
    FROM usuarios u
    LEFT JOIN usuario_papeis_legado p ON p.usuario_id = u.id
    GROUP BY u.id
    HAVING COUNT(p.papel) <> 1
  ) THEN
    RAISE EXCEPTION 'Cada usuário existente deve ter exatamente um papel para migrar para o novo catálogo';
  END IF;
END
$$;

CREATE TABLE usuario_papeis (
  codigo CHAR(1) CONSTRAINT pk_catalogo_usuario_papeis PRIMARY KEY,
  nome VARCHAR(30) NOT NULL UNIQUE
);

INSERT INTO usuario_papeis (codigo, nome)
VALUES ('1', 'ALUNO'), ('2', 'INSTRUTOR');

UPDATE usuarios u
SET papel_codigo = catalogo.codigo
FROM usuario_papeis_legado legado
JOIN usuario_papeis catalogo ON catalogo.nome = legado.papel
WHERE legado.usuario_id = u.id;

ALTER TABLE usuarios
  ALTER COLUMN papel_codigo SET NOT NULL,
  ADD CONSTRAINT fk_usuarios_papel
    FOREIGN KEY (papel_codigo) REFERENCES usuario_papeis (codigo);

DROP TABLE usuario_papeis_legado;
