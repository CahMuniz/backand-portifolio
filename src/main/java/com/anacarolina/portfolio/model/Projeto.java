package com.anacarolina.portfolio.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Entidade JPA "Projeto".
 *
 * Representa um item da vitrine de projetos do portfólio.
 * Ter essa entidade no banco permite cadastrar novos projetos sem
 * precisar editar o HTML manualmente — basta fazer uma requisição
 * POST para a API (ex.: através de um futuro painel administrativo).
 */
@Entity
@Table(name = "projetos")
public class Projeto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O título do projeto não pode ficar em branco.")
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String titulo;

    @NotBlank(message = "A descrição do projeto não pode ficar em branco.")
    @Size(max = 600)
    @Column(nullable = false, length = 600)
    private String descricao;

    // Lista de tecnologias em formato texto simples, separadas por vírgula
    // (ex.: "Java, Spring Boot, MySQL"), para manter o modelo simples.
    @Column(length = 200)
    private String tecnologias;

    @Column(name = "link_repositorio", length = 255)
    private String linkRepositorio;

    @Column(name = "link_demonstracao", length = 255)
    private String linkDemonstracao;

    public Projeto() {
    }

    public Projeto(String titulo, String descricao, String tecnologias, String linkRepositorio, String linkDemonstracao) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.tecnologias = tecnologias;
        this.linkRepositorio = linkRepositorio;
        this.linkDemonstracao = linkDemonstracao;
    }

    // ---------------- Getters e Setters ----------------

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getTecnologias() {
        return tecnologias;
    }

    public void setTecnologias(String tecnologias) {
        this.tecnologias = tecnologias;
    }

    public String getLinkRepositorio() {
        return linkRepositorio;
    }

    public void setLinkRepositorio(String linkRepositorio) {
        this.linkRepositorio = linkRepositorio;
    }

    public String getLinkDemonstracao() {
        return linkDemonstracao;
    }

    public void setLinkDemonstracao(String linkDemonstracao) {
        this.linkDemonstracao = linkDemonstracao;
    }
}
