package com.anacarolina.portfolio.service;

import com.anacarolina.portfolio.exception.RecursoNaoEncontradoException;
import com.anacarolina.portfolio.model.Projeto;
import com.anacarolina.portfolio.repository.ProjetoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Camada de serviço de Projeto — mesma estrutura do ComentarioService,
 * cuidando das regras de negócio do CRUD de projetos do portfólio.
 */
@Service
public class ProjetoService {

    private final ProjetoRepository projetoRepository;

    @Autowired
    public ProjetoService(ProjetoRepository projetoRepository) {
        this.projetoRepository = projetoRepository;
    }

    /** CREATE */
    public Projeto criar(Projeto projeto) {
        return projetoRepository.save(projeto);
    }

    /** READ — todos */
    public List<Projeto> listarTodos() {
        return projetoRepository.findAll();
    }

    /** READ — por id */
    public Projeto buscarPorId(Long id) {
        return projetoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Projeto com id " + id + " não encontrado."));
    }

    /** UPDATE */
    public Projeto atualizar(Long id, Projeto dadosNovos) {
        Projeto projetoExistente = buscarPorId(id);
        projetoExistente.setTitulo(dadosNovos.getTitulo());
        projetoExistente.setDescricao(dadosNovos.getDescricao());
        projetoExistente.setTecnologias(dadosNovos.getTecnologias());
        projetoExistente.setLinkRepositorio(dadosNovos.getLinkRepositorio());
        projetoExistente.setLinkDemonstracao(dadosNovos.getLinkDemonstracao());
        return projetoRepository.save(projetoExistente);
    }

    /** DELETE */
    public void apagar(Long id) {
        Projeto projetoExistente = buscarPorId(id);
        projetoRepository.delete(projetoExistente);
    }
}
