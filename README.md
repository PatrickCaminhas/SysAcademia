# TáPago — Primeira entrega do Sistema de Academia

Starter didático de Spring Boot com Thymeleaf, PostgreSQL, Flyway e autenticação por banco de dados (Spring Security).

## Configuração do Spring Initializr

- Project: Maven; Language: Java; Packaging: Jar; Java: 21
- Group: `br.com.academia`; Artifact: `academia`; Package: `br.com.academia`
- Spring Boot usado no projeto: `3.5.7` (versão estável explícita para reproduzir a configuração).
- Dependências: Spring Web, Thymeleaf, Spring Security, Spring Data JPA, Validation, PostgreSQL Driver, Flyway Migration (com módulo PostgreSQL).

## Execução

Pré-requisitos: JDK 21, Docker Desktop com Linux containers e Maven 3.9+ (ou execute pela IDE importando o `pom.xml`).

1. Na pasta raiz, execute: `docker compose up -d`
2. Aguarde o banco estar saudável: `docker compose ps`
3. No PowerShell: `$env:SPRING_PROFILES_ACTIVE="dev"`
4. Na mesma janela: `mvn spring-boot:run`
5. Acesse: http://localhost:8080

Contas APENAS para desenvolvimento (criadas na primeira execução com perfil `dev`):

- Aluno: `aluno@local.test` / `Aluno@123`
- Instrutor: `instrutor@local.test` / `Instrutor@123`


## Rotas


### Rota comum:
- `/`: Página inicial.
- `/login`: formulário de login.
- `POST /logout`: encerra a sessão.
- `/painel`: redirecionamento segundo papel.

### Rota Aluno:
- `/aluno`: Dashboard do aluno, exige `ROLE_ALUNO`.
- `/treino`: Dashboard do aluno, exige `ROLE_ALUNO`.
- `/aluno`: Dashboard do aluno, exige `ROLE_ALUNO`.
- `/aluno`: Dashboard do aluno, exige `ROLE_ALUNO`.

- `/instrutor`: Dashboard do instrutor, exige `ROLE_INSTRUTOR`

## Observações

- As telas de fichas, execução, relatórios e cadastro são placeholders intencionais: os módulos serão implementados posteriormente.
- PostgreSQL usa senha local de laboratório definida em `compose.yml`; mude credenciais antes de qualquer deploy.
- O Bootstrap é carregado por CDN; internet é necessária para estilos externos.
- Sem perfil dev não há contas automaticamente criadas.
- As permissões por registro (cada instrutor só acessa seus alunos) serão desenvolvidas no módulo de vínculos, antes de expor dados pessoais.
