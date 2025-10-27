package com.snsolutions.vidaplus.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.snsolutions.vidaplus.entity.Leito;
@Repository
public interface LeitoDAO extends JpaRepository<Leito, Long> {

}
