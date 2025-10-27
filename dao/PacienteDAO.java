package com.snsolutions.vidaplus.dao;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.snsolutions.vidaplus.entity.Paciente;

@Repository
public interface PacienteDAO extends JpaRepository<Paciente, Long> { 
	Optional<Paciente> findByEmail(String email);
}