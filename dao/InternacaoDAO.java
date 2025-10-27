package com.snsolutions.vidaplus.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.snsolutions.vidaplus.entity.Internacao;

@Repository
public interface InternacaoDAO extends JpaRepository<Internacao, Long> {

}
