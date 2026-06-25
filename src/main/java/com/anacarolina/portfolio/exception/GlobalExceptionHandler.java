package com.anacarolina.portfolio.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * Tratador global de exceções da API.
 *
 * Por que isso importa para SEGURANÇA:
 *  - Sem um tratador centralizado, um erro inesperado poderia
 *    devolver para quem está usando a API um "stack trace" completo
 *    (detalhes internos do servidor), o que é uma má prática de
 *    segurança (vaza informações sobre a implementação).
 *  - Aqui, qualquer erro é convertido em uma resposta padronizada,
 *    sem detalhes sensíveis, sempre em JSON e com o status HTTP
 *    correto.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    // Tratamento para quando um recurso (comentário/projeto) não é encontrado.
    @ExceptionHandler(RecursoNaoEncontradoException.class)
    public ResponseEntity<Map<String, Object>> tratarRecursoNaoEncontrado(RecursoNaoEncontradoException excecao) {
        Map<String, Object> corpoDaResposta = new HashMap<>();
        corpoDaResposta.put("timestamp", LocalDateTime.now());
        corpoDaResposta.put("status", HttpStatus.NOT_FOUND.value());
        corpoDaResposta.put("erro", "Recurso não encontrado");
        corpoDaResposta.put("mensagem", excecao.getMessage());
        return new ResponseEntity<>(corpoDaResposta, HttpStatus.NOT_FOUND);
    }

    // Tratamento para erros de validação (ex.: @NotBlank, @Size nos campos do formulário).
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> tratarErrosDeValidacao(MethodArgumentNotValidException excecao) {
        Map<String, String> camposComErro = new HashMap<>();
        for (FieldError erro : excecao.getBindingResult().getFieldErrors()) {
            camposComErro.put(erro.getField(), erro.getDefaultMessage());
        }

        Map<String, Object> corpoDaResposta = new HashMap<>();
        corpoDaResposta.put("timestamp", LocalDateTime.now());
        corpoDaResposta.put("status", HttpStatus.BAD_REQUEST.value());
        corpoDaResposta.put("erro", "Dados inválidos");
        corpoDaResposta.put("campos", camposComErro);
        return new ResponseEntity<>(corpoDaResposta, HttpStatus.BAD_REQUEST);
    }

    // Rede de segurança final: qualquer outro erro não previsto cai aqui,
    // evitando que detalhes internos do servidor sejam expostos.
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> tratarErroGenerico(Exception excecao) {
        Map<String, Object> corpoDaResposta = new HashMap<>();
        corpoDaResposta.put("timestamp", LocalDateTime.now());
        corpoDaResposta.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value());
        corpoDaResposta.put("erro", "Erro interno no servidor");
        corpoDaResposta.put("mensagem", "Algo deu errado. Tente novamente em alguns instantes.");
        return new ResponseEntity<>(corpoDaResposta, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
