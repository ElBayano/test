package com.snsolutions.vidaplus.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.snsolutions.vidaplus.entity.Receita;

/**
 * Repositório JPA para a entidade Receita.
 * Permite operações CRUD básicas e define métodos de busca customizados, se necessário.
 * Extende JpaRepository com a entidade (Receita) e o tipo da chave primária (Long).
 */
@Repository
public interface ReceitaDAO extends JpaRepository<Receita, Long> {
    // Métodos de busca adicionais podem ser definidos aqui.
}
