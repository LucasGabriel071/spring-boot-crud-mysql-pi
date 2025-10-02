package com.seuprojeto.repository;

import com.seuprojeto.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Estendendo JpaRepository, ganhamos todas as operações CRUD básicas (save, findAll, findById, deleteById, etc.)
@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
    
    // Podemos adicionar métodos de pesquisa personalizados aqui se precisarmos.
    // Exemplo para a funcionalidade de Pesquisa:
    // List<Produto> findByNomeContainingIgnoreCase(String nome);
}