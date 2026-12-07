
package br.com.academia.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

@Component
public class ScriptPaginaInterceptor implements HandlerInterceptor {

    @Override
    public void postHandle(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler,
            ModelAndView modelAndView) {

        if (modelAndView == null) {
            return;
        }

        String view = modelAndView.getViewName();

        // Ignora redirects, forwards e views sem nome
        if (view == null || !view.matches("[a-zA-Z0-9_/-]+")) {
            return;
        }

        String caminho = "static/js/" + view + ".js";

        ClassPathResource recurso = new ClassPathResource(caminho);

        if (recurso.exists() && recurso.isReadable()) {
            modelAndView.addObject(
                "scriptPagina",
                "/js/" + view + ".js"
            );
        }
    }
}
