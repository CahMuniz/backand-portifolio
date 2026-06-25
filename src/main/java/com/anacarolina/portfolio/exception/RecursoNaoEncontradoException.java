package com.anacarolina.portfolio.exception;

/**
 * Exceção lançada quando alguém tenta buscar, editar ou apagar um
 * registro (comentário/projeto) que não existe no banco de dados.
 *
 * Ter uma exceção própria (em vez de usar uma genérica do Java)
 * deixa o código mais legível e permite tratar esse erro de forma
 * específica no GlobalExceptionHandler, devolvendo um HTTP 404
 * (Não Encontrado) com uma mensagem clara para quem consome a API.
 */
public class RecursoNaoEncontradoException extends RuntimeException {

    public RecursoNaoEncontradoException(String mensagem) {
        super(mensagem);
    }
}
