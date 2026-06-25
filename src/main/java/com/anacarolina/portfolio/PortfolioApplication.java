package com.anacarolina.portfolio;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Classe principal da aplicação.
 *
 * Passo a passo do que acontece quando você executa este arquivo
 * (botão "Run" no VSCode/IntelliJ, ou comando "mvn spring-boot:run"):
 *   1) O Spring Boot lê as configurações em application.properties;
 *   2) Conecta-se ao banco de dados MySQL configurado;
 *   3) Cria automaticamente os componentes anotados com
 *      @RestController, @Service e @Repository (Injeção de Dependência);
 *   4) Sobe um servidor web (Tomcat embutido) na porta configurada
 *      (por padrão, 8080), deixando a API pronta para receber
 *      requisições HTTP do front-end.
 */
@SpringBootApplication // Atalho que liga: @Configuration + @EnableAutoConfiguration + @ComponentScan
public class PortfolioApplication {

    public static void main(String[] args) {
        // Ponto de entrada do programa Java: é aqui que tudo começa.
        SpringApplication.run(PortfolioApplication.class, args);
        System.out.println("🦋 API do portfólio de Ana Carolina rodando em http://localhost:8080");
    }
}
