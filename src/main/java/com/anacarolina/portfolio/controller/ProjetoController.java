package com.anacarolina.portfolio.controller;

import com.anacarolina.portfolio.model.Projeto;
import com.anacarolina.portfolio.service.ProjetoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller REST de Projeto — segue exatamente o mesmo padrão do
 * ComentarioController, expondo o CRUD de projetos do portfólio.
 *
 *   GET    /api/projetos
 *   GET    /api/projetos/{id}
 *   POST   /api/projetos
 *   PUT    /api/projetos/{id}
 *   DELETE /api/projetos/{id}
 */
@RestController
@RequestMapping("/api/projetos")
public class ProjetoController {

    private final ProjetoService projetoService;

    @Autowired
    public ProjetoController(ProjetoService projetoService) {
        this.projetoService = projetoService;
    }

    @PostMapping
    public ResponseEntity<Projeto> criar(@Valid @RequestBody Projeto projeto) {
        Projeto projetoCriado = projetoService.criar(projeto);
        return ResponseEntity.status(HttpStatus.CREATED).body(projetoCriado);
    }

    @GetMapping
    public ResponseEntity<List<Projeto>> listarTodos() {
        return ResponseEntity.ok(projetoService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Projeto> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(projetoService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Projeto> atualizar(@PathVariable Long id, @Valid @RequestBody Projeto dadosNovos) {
        return ResponseEntity.ok(projetoService.atualizar(id, dadosNovos));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> apagar(@PathVariable Long id) {
        projetoService.apagar(id);
        return ResponseEntity.noContent().build();
    }
}
