package com.anacarolina.portfolio.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Entidade JPA "Comentario".
 *
 * Cada instância desta classe representa, em memória (dentro do
 * código Java), uma LINHA da tabela "comentarios" no banco MySQL.
 * A anotação @Entity é o que faz essa "tradução" automática entre
 * objeto Java <-> linha de banco de dados (chamada de ORM —
 * Mapeamento Objeto-Relacional).
 */
@Entity
@Table(name = "comentarios")
public class Comentario {

    // --------------------------------------------------------------
    // ATRIBUTOS (colunas da tabela)
    // --------------------------------------------------------------

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // MySQL gera o ID automaticamente (AUTO_INCREMENT)
    private Long id;

    @NotBlank(message = "O nome não pode ficar em branco.")
    @Size(max = 60, message = "O nome deve ter no máximo 60 caracteres.")
    @Column(nullable = false, length = 60)
    private String nome;

    @NotBlank(message = "O comentário não pode ficar em branco.")
    @Size(max = 500, message = "O comentário deve ter no máximo 500 caracteres.")
    @Column(nullable = false, length = 500)
    private String texto;

    @Column(name = "data_criacao", nullable = false, updatable = false)
    private LocalDateTime dataCriacao;

    @Column(name = "data_edicao")
    private LocalDateTime dataEdicao;

    // --------------------------------------------------------------
    // CONSTRUTORES
    // --------------------------------------------------------------

    // Construtor vazio: exigido pelo JPA/Hibernate para conseguir
    // criar objetos automaticamente ao ler os dados do banco.
    public Comentario() {
    }

    public Comentario(String nome, String texto) {
        this.nome = nome;
        this.texto = texto;
    }

    // --------------------------------------------------------------
    // MÉTODOS DE CICLO DE VIDA (executados automaticamente pelo JPA)
    // --------------------------------------------------------------

    @PrePersist // Executado automaticamente UMA vez, antes do primeiro "salvar" (INSERT).
    protected void aoCriar() {
        this.dataCriacao = LocalDateTime.now();
    }

    @PreUpdate // Executado automaticamente antes de cada "atualizar" (UPDATE).
    protected void aoAtualizar() {
        this.dataEdicao = LocalDateTime.now();
    }

    // --------------------------------------------------------------
    // GETTERS E SETTERS
    // (usados pelo Spring/Jackson para converter este objeto em JSON
    //  e vice-versa, ao responder/receber requisições HTTP)
    // --------------------------------------------------------------

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public LocalDateTime getDataEdicao() {
        return dataEdicao;
    }
}
