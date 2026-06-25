package com.anacarolina.portfolio.repository;

import com.anacarolina.portfolio.model.Comentario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositório de Comentario.
 *
 * Ao estender JpaRepository, esta interface já "ganha de graça"
 * métodos prontos para todas as operações de CRUD, sem precisar
 * escrever nenhuma linha de SQL:
 *   - save(comentario)      -> CREATE / UPDATE
 *   - findById(id)          -> READ (um registro)
 *   - findAll()             -> READ (todos os registros)
 *   - deleteById(id)        -> DELETE
 *
 * O Spring Data JPA gera a implementação dessa interface
 * automaticamente em tempo de execução.
 */
@Repository
public interface ComentarioRepository extends JpaRepository<Comentario, Long> {
    // Se no futuro for necessário, por exemplo, buscar comentários
    // por nome, basta declarar o método e o Spring cria a consulta
    // automaticamente a partir do nome do método, por exemplo:
    //
    //   List<Comentario> findByNomeContainingIgnoreCase(String nome);
}
