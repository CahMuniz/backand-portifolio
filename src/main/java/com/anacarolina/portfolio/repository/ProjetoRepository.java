package com.anacarolina.portfolio.repository;

import com.anacarolina.portfolio.model.Projeto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositório de Projeto — mesmo princípio do ComentarioRepository:
 * herda automaticamente os métodos de CRUD do Spring Data JPA.
 */
@Repository
public interface ProjetoRepository extends JpaRepository<Projeto, Long> {
}
