package br.com.academia.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.servlet.util.matcher.PathPatternRequestMatcher;
import org.springframework.security.web.util.matcher.OrRequestMatcher;
import org.springframework.security.web.util.matcher.RequestMatcher;
import jakarta.servlet.DispatcherType;
import org.springframework.http.HttpMethod;

@Configuration
public class SecurityConfig {
    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http, UserDetailsService usuarioDetailsService)
            throws Exception {
        var paths = PathPatternRequestMatcher.withDefaults();
        RequestMatcher paginasAluno = new OrRequestMatcher(
                paths.matcher("/aluno"), paths.matcher("/treino"),
                paths.matcher("/fichas"), paths.matcher("/perfil"));
        RequestMatcher paginasInstrutor = paths.matcher("/instrutor");
        RequestMatcher paginasPorPapel = new OrRequestMatcher(paginasAluno, paginasInstrutor);

        return http
                .authorizeHttpRequests(auth -> auth
                        .dispatcherTypeMatchers(DispatcherType.ERROR, DispatcherType.FORWARD).permitAll()
                        .requestMatchers("/", "/login", "/css/**", "/js/**", "/images/**", "/error").permitAll()
                        .requestMatchers(HttpMethod.GET, "/cadastro").permitAll()
                        .requestMatchers(paginasAluno).hasRole("ALUNO")                        
                        .requestMatchers(HttpMethod.POST, "/api/fichas").hasRole("ALUNO")
                        .requestMatchers(HttpMethod.GET, "/api/fichas/categorias",
                                "/api/fichas/categorias/*/exercicios").hasRole("ALUNO")
                        .requestMatchers(paginasInstrutor).hasRole("INSTRUTOR")
                        .requestMatchers("/webjars/**").permitAll()
                        .anyRequest().authenticated() )
                .exceptionHandling(errors -> errors.defaultAccessDeniedHandlerFor(
                        (request, response, denied) -> response.sendError(HttpStatus.NOT_FOUND.value()),
                        request -> ("GET".equals(request.getMethod()) || "HEAD".equals(request.getMethod()))
                                && paginasPorPapel.matches(request)))
                .userDetailsService(usuarioDetailsService)
                .formLogin(form -> form.loginPage("/login").defaultSuccessUrl("/painel", true).permitAll())
                .logout(logout -> logout.logoutSuccessUrl("/?saiu"))
                .build();
    }
}
