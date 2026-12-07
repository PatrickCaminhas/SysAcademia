package br.com.academia.usuario;

import br.com.academia.usuario.model.Papel;
import br.com.academia.usuario.model.Usuario;
import br.com.academia.usuario.repository.PapelRepository;
import br.com.academia.usuario.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@Profile("dev")
public class DevUsuarios {
    @Bean
    ApplicationRunner criarUsuariosDeDemonstracao(UsuarioRepository repository, PapelRepository papeis,
        PasswordEncoder encoder,
        @Value("${app.demo.aluno-password}") String alunoSenha,
        @Value("${app.demo.instrutor-password}") String instrutorSenha) {
        return args -> {
            if (repository.findByEmailIgnoreCase("aluno@local.test").isEmpty()) {
                var papelAluno = papeis.findById(Papel.CODIGO_ALUNO).orElseThrow();
                repository.save(new Usuario("Aluno Demonstração", "aluno@local.test", encoder.encode(alunoSenha), papelAluno));
            }
            if (repository.findByEmailIgnoreCase("instrutor@local.test").isEmpty()) {
                var papelInstrutor = papeis.findById(Papel.CODIGO_INSTRUTOR).orElseThrow();
                repository.save(new Usuario("Instrutor Demonstração", "instrutor@local.test", encoder.encode(instrutorSenha), papelInstrutor));
            }
        };
    }
}
