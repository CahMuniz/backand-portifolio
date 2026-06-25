package com.anacarolina.portfolio.service;

import com.anacarolina.portfolio.exception.RecursoNaoEncontradoException;
import com.anacarolina.portfolio.model.Comentario;
import com.anacarolina.portfolio.repository.ComentarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Camada de SERVIÇO (regras de negócio) de Comentario.
 *
 * Por que separar Service de Controller e Repository?
 *   Controller  -> recebe a requisição HTTP (a "porta de entrada");
 *   Service     -> decide O QUE fazer com os dados (regras de negócio);
 *   Repository  -> conversa com o banco de dados.
 * Essa separação em camadas é uma boa prática de arquitetura: cada
 * classe tem uma única responsabilidade, o que facilita testes,
 * manutenção e evolução do sistema (princípio da Responsabilidade
 * Única, um dos pilares do SOLID em Orientação a Objetos).
 */
@Service
public class ComentarioService {

    private final ComentarioRepository comentarioRepository;

    // Injeção de dependência via construtor: o Spring entrega
    // automaticamente uma instância de ComentarioRepository aqui.
    @Autowired
    public ComentarioService(ComentarioRepository comentarioRepository) {
        this.comentarioRepository = comentarioRepository;
    }

    /** CREATE — cria e salva um novo comentário no banco de dados. */
    public Comentario criar(Comentario comentario) {
        return comentarioRepository.save(comentario);
    }

    /** READ — retorna todos os comentários cadastrados. */
    public List<Comentario> listarTodos() {
        return comentarioRepository.findAll();
    }

    /** READ — busca um único comentário pelo id, ou lança erro 404 se não existir. */
    public Comentario buscarPorId(Long id) {
        return comentarioRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Comentário com id " + id + " não encontrado."));
    }

    /** UPDATE — atualiza o nome e o texto de um comentário existente. */
    public Comentario atualizar(Long id, Comentario dadosNovos) {
        Comentario comentarioExistente = buscarPorId(id);
        comentarioExistente.setNome(dadosNovos.getNome());
        comentarioExistente.setTexto(dadosNovos.getTexto());
        return comentarioRepository.save(comentarioExistente);
    }

    /** DELETE — remove um comentário do banco de dados. */
    public void apagar(Long id) {
        Comentario comentarioExistente = buscarPorId(id); // garante que existe antes de apagar
        comentarioRepository.delete(comentarioExistente);
    }
}
