package com.snsolutions.vidaplus.dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.snsolutions.vidaplus.entity.Profissional;
@Repository
public interface ProfissionalDAO extends JpaRepository<Profissional, Long> {
 Optional<Profissional> findByEmail(String email); // ESSENCIAL
}
