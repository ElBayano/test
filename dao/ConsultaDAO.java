package com.snsolutions.vidaplus.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.snsolutions.vidaplus.entity.Consulta;

@Repository
public interface ConsultaDAO extends JpaRepository<Consulta, Long> {

}
