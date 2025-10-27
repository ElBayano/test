package com.snsolutions.vidaplus.entity;

import java.util.Date;

import com.snsolutions.vidaplus.entity.enums.tipoUsuarios;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;


@Entity
public class Paciente extends Usuario {

	@OneToOne( cascade = CascadeType.ALL)
	@JoinColumn(name = "idProntuario", nullable = true)
	private Prontuario prontuario;
	

	
	public Paciente() {

	}
	public Paciente(Long id, String nome, String cpf, Date dataNascimento, String email, String hashSenha, Prontuario prontuario) {
		super(id, nome, cpf, dataNascimento, email, hashSenha, tipoUsuarios.PACIENTE);
		this.prontuario = prontuario;
	}


	public Prontuario getProntuario() {
		return prontuario;
	}


	public void setProntuario(Prontuario prontuario) {
		this.prontuario = prontuario;
	}


	
	
	
}
