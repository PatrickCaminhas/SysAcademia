package br.com.academia.web;

import br.com.academia.usuario.repository.UsuarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.server.ResponseStatusException;

@Controller
public class PaginaController {
    private final UsuarioRepository usuarios;

    public PaginaController(UsuarioRepository usuarios) {
        this.usuarios = usuarios;
    }

    @GetMapping("/")
    String inicio(Authentication auth) {
        return auth == null ? "inicio" : "redirect:/painel";
    }
    
    
    @GetMapping("/cadastro")
    String cadastro(Authentication auth) {
        return auth == null ? "cadastro" : "redirect:/painel";
    }

    @GetMapping("/login")
    String login(Authentication auth) {
        return auth == null ? "login" : "redirect:/painel";
    }

    

    @GetMapping("/painel")
    String painel(Authentication auth) {
        boolean aluno = auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ALUNO"));
        boolean instrutor = auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_INSTRUTOR"));
        if (aluno)
            return "redirect:/aluno";
        if (instrutor)
            return "redirect:/instrutor";
        throw new ResponseStatusException(HttpStatus.FORBIDDEN);
    }

    @GetMapping("/aluno")
    public String painelAluno(
            Authentication auth,
            Model model) {

        model.addAttribute("tipoPainel", "ALUNO");
        model.addAttribute("paginaAtiva", "dashboard");
        model.addAttribute(
                "nome",
                usuarios.findByEmailIgnoreCase(auth.getName())
                        .orElseThrow()
                        .getNome());

        return "aluno/painel";
    }

    @GetMapping("/treino")
    public String painelTreino(
            Authentication auth,
            Model model) {

        model.addAttribute("tipoPainel", "ALUNO");
        model.addAttribute("paginaAtiva", "treino");
        model.addAttribute(
                "nome",
                usuarios.findByEmailIgnoreCase(auth.getName())
                        .orElseThrow()
                        .getNome());

        return "aluno/treino";
    }

    @GetMapping("/fichas")
    public String painelFichas(
            Authentication auth,
            Model model) {

        model.addAttribute("tipoPainel", "ALUNO");
        model.addAttribute("paginaAtiva", "fichas");
        model.addAttribute(
                "nome",
                usuarios.findByEmailIgnoreCase(auth.getName())
                        .orElseThrow()
                        .getNome());

        return "aluno/fichas";
    }

    @GetMapping("/perfil")
    public String painelPerfil(
            Authentication auth,
            Model model) {

        model.addAttribute("tipoPainel", "ALUNO");
        model.addAttribute("paginaAtiva", "perfil");
        model.addAttribute(
                "nome",
                usuarios.findByEmailIgnoreCase(auth.getName())
                        .orElseThrow()
                        .getNome());

        return "aluno/perfil";
    }

    @GetMapping("/instrutor")
    public String painelInstrutor(
            Authentication auth,
            Model model) {

        model.addAttribute("tipoPainel", "INSTRUTOR");
        model.addAttribute("paginaAtiva", "dashboard");
        model.addAttribute(
                "nome",
                usuarios.findByEmailIgnoreCase(auth.getName())
                        .orElseThrow()
                        .getNome());

        return "instrutor/painel";
    }
}
