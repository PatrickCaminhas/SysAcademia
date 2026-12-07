
package br.com.academia.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    private final ScriptPaginaInterceptor scriptPaginaInterceptor;

    public WebConfig(ScriptPaginaInterceptor scriptPaginaInterceptor) {
        this.scriptPaginaInterceptor = scriptPaginaInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {

        registry.addInterceptor(scriptPaginaInterceptor)
                .addPathPatterns("/**")
                .excludePathPatterns(
                    "/css/**",
                    "/js/**",
                    "/images/**",
                    "/webjars/**"
                );
    }
}
