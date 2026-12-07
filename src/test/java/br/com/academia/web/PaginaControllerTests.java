package br.com.academia.web;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.web.server.ResponseStatusException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PaginaControllerTests {
    private final PaginaController controller = new PaginaController(null);

    @Test
    void visitantesAcessamAsPaginasPublicas() {
        assertEquals("inicio", controller.inicio(null));
        assertEquals("login", controller.login(null));
        assertEquals("cadastro", controller.cadastro(null));
    }

    @Test
    void usuariosAutenticadosSaoEncaminhadosAoPainelDoPapel() {
        var aluno = autenticacao("ROLE_ALUNO");
        var instrutor = autenticacao("ROLE_INSTRUTOR");

        assertEquals("redirect:/painel", controller.inicio(aluno));
        assertEquals("redirect:/painel", controller.login(instrutor));
        assertEquals("redirect:/painel", controller.cadastro(aluno));
        assertEquals("redirect:/aluno", controller.painel(aluno));
        assertEquals("redirect:/instrutor", controller.painel(instrutor));
    }

    @Test
    void papelSemPainelRecebeAcessoNegado() {
        var usuario = autenticacao("ROLE_SEM_PAINEL");
        var erro = assertThrows(ResponseStatusException.class, () -> controller.painel(usuario));

        assertEquals(HttpStatus.FORBIDDEN, erro.getStatusCode());
    }

    private UsernamePasswordAuthenticationToken autenticacao(String papel) {
        return UsernamePasswordAuthenticationToken.authenticated(
                "usuario@example.test", null, AuthorityUtils.createAuthorityList(papel));
    }
}
