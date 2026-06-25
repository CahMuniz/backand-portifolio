package com.anacarolina.portfolio.controller;

import com.anacarolina.portfolio.model.Comentario;
import com.anacarolina.portfolio.service.ComentarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller REST de Comentario.
 *
 * Esta classe expõe os ENDPOINTS (URLs) que o front-end (script.js)
 * consome via fetch(). Cada método HTTP representa uma operação do
 * CRUD:
 *
 *   GET    /api/comentarios       -> listar todos (READ)
 *   GET    /api/comentarios/{id}  -> buscar um (READ)
 *   POST   /api/comentarios       -> criar (CREATE)
 *   PUT    /api/comentarios/{id}  -> editar (UPDATE)
 *   DELETE /api/comentarios/{id}  -> apagar (DELETE)
 */
@RestController                       // Diz ao Spring que esta classe responde requisições HTTP em JSON
@RequestMapping("/api/comentarios")   // Prefixo de URL comum a todos os métodos desta classe
public class ComentarioController {

    private final ComentarioService comentarioService;

    @Autowired
    public ComentarioController(ComentarioService comentarioService) {
        this.comentarioService = comentarioService;
    }

    // ---------------------------------------------------------------
    // CREATE — POST /api/comentarios
    // ---------------------------------------------------------------
    @PostMapping
    public ResponseEntity<Comentario> criar(@Valid @RequestBody Comentario comentario) {
        // @Valid aciona as validações declaradas na entidade (@NotBlank, @Size),
        // protegendo o banco contra dados vazios ou maiores que o permitido.
        Comentario comentarioCriado = comentarioService.criar(comentario);
        return ResponseEntity.status(HttpStatus.CREATED).body(comentarioCriado);
    }

    // ---------------------------------------------------------------
    // READ — GET /api/comentarios  (lista todos, do mais recente primeiro)
    // ---------------------------------------------------------------
    @GetMapping
    public ResponseEntity<List<Comentario>> listarTodos() {
        List<Comentario> comentarios = comentarioService.listarTodos();
        return ResponseEntity.ok(comentarios);
    }

    // ---------------------------------------------------------------
    // READ — GET /api/comentarios/{id}  (busca um único comentário)
    // ---------------------------------------------------------------
    @GetMapping("/{id}")
    public ResponseEntity<Comentario> buscarPorId(@PathVariable Long id) {
        Comentario comentario = comentarioService.buscarPorId(id);
        return ResponseEntity.ok(comentario);
    }

    // ---------------------------------------------------------------
    // UPDATE — PUT /api/comentarios/{id}
    // ---------------------------------------------------------------
    @PutMapping("/{id}")
    public ResponseEntity<Comentario> atualizar(@PathVariable Long id, @Valid @RequestBody Comentario dadosNovos) {
        Comentario comentarioAtualizado = comentarioService.atualizar(id, dadosNovos);
        return ResponseEntity.ok(comentarioAtualizado);
    }

    // ---------------------------------------------------------------
    // DELETE — DELETE /api/comentarios/{id}
    // ---------------------------------------------------------------
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> apagar(@PathVariable Long id) {
        comentarioService.apagar(id);
        return ResponseEntity.noContent().build(); // HTTP 204: sucesso, sem conteúdo para devolver
    }
}
