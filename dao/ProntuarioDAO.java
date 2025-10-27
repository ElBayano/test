package com.snsolutions.vidaplus.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.snsolutions.vidaplus.entity.Prontuario;

/**
 * Repositório JPA para a entidade Prontuario.
 * Permite operações CRUD básicas e define métodos de busca customizados, se necessário.
 * Extende JpaRepository com a entidade (Prontuario) e o tipo da chave primária (Long).
 */
@Repository
public interface ProntuarioDAO extends JpaRepository<Prontuario, Long> {
    // Métodos de busca adicionais podem ser definidos aqui.
}
