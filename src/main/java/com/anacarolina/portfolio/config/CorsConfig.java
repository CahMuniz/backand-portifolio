package com.anacarolina.portfolio.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Configuração de CORS (Cross-Origin Resource Sharing).
 *
 * O que é e por que isso é uma questão de SEGURANÇA:
 *   O front-end (ex.: https://seu-projeto.vercel.app) e o back-end
 *   (ex.: https://seu-backend.onrender.com) ficam em domínios
 *   diferentes. Por padrão, navegadores bloqueiam essa comunicação
 *   entre domínios diferentes (política de mesma origem). O CORS é
 *   quem autoriza, de forma explícita e controlada, quais domínios
 *   têm permissão para chamar esta API — em vez de liberar "*"
 *   (qualquer site do mundo), o que seria um risco de segurança.
 *
 * A URL liberada vem de uma variável de ambiente (app.frontend-url),
 * configurada no application.properties — assim você não precisa
 * alterar código Java para trocar o domínio do front-end.
 */
@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Value("${app.frontend-url}")
    private String urlDoFrontend;

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")                       // aplica-se a todas as rotas da API
                .allowedOrigins(urlDoFrontend, "http://localhost:3306", "http://127.0.0.1:5500")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(false)
                .maxAge(3600);
    }
}
