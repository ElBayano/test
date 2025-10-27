package com.snsolutions.vidaplus.dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.snsolutions.vidaplus.entity.Administrador;

@Repository
public interface AdministradorDAO  extends JpaRepository <Administrador, Long>{
	Optional<Administrador> findByEmail(String email);

}
