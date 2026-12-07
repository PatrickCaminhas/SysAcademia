package br.com.academia.ficha.web;

import br.com.academia.ficha.dto.CadastroFichaRequest;
import br.com.academia.ficha.repository.CatalogoFichaRepository;
import br.com.academia.ficha.repository.CatalogoFichaRepository.Opcao;
import br.com.academia.ficha.service.FichaService;
import jakarta.validation.Valid;

import java.security.Principal;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/fichas")
public class FichaApiController {
    private final FichaService fichaService;
    private final CatalogoFichaRepository catalogo;

    public FichaApiController(FichaService fichaService, CatalogoFichaRepository catalogo) {
        this.fichaService = fichaService;
        this.catalogo = catalogo;
    }

    @GetMapping("/categorias")
    public List<Opcao> listarCategorias() {
        return catalogo.listarCategorias();
    }

    @GetMapping("/categorias/{categoriaId}/exercicios")
    public List<Opcao> listarExercicios(@PathVariable long categoriaId, Principal principal) {
        return catalogo.listarExercicios(categoriaId, principal.getName());
    }

    @PostMapping
    public ResponseEntity<FichaCriadaResponse> cadastrar(
        @Valid @RequestBody CadastroFichaRequest dados,
        Principal principal
    ) {
        Long id = fichaService.cadastrar(principal.getName(), dados);

        return ResponseEntity.status(HttpStatus.CREATED)
            .body(new FichaCriadaResponse(id));
    }

    public record FichaCriadaResponse(Long id) {}
}
