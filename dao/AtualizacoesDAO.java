package com.snsolutions.vidaplus.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.snsolutions.vidaplus.entity.Atualizacoes;

@Repository
public interface AtualizacoesDAO extends JpaRepository<Atualizacoes, Long> {

}
