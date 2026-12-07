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
- `/cadastro`: formulário de cadastro de aluno.
- `/logout`: encerra a sessão.
- `/painel`: redirecionamento segundo papel.

### Rota Aluno:
- `/aluno`: Dashboard do aluno, exige `ROLE_ALUNO`.
- `/treino`: Marcação dos treinos da ficha atual, exige `ROLE_ALUNO`.
- `/aluno`: Perfil do aluno, exige `ROLE_ALUNO`.
- `/treino`: Ficha do aluno, exige `ROLE_ALUNO`.

- `/instrutor`: Dashboard do instrutor, exige `ROLE_INSTRUTOR`


