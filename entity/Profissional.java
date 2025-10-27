package com.snsolutions.vidaplus.entity;

import java.util.Date;

import com.snsolutions.vidaplus.entity.enums.tipoUsuarios;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;


@Entity
@Table(name="Profissional")
public class Profissional extends Usuario {

	
	@Column(name ="crm", nullable = false, unique= true)
	private String crm;
	
	

	public Profissional() {

	}

	public Profissional(Long id, String nome, String cpf, Date dataNascimento, String email, String hashSenha, String crm) {
		super(id, nome, cpf, dataNascimento, email, hashSenha, tipoUsuarios.PROFISSIONAL);
		this.crm = crm;
	}

	public String getCrm() {
		return crm;
	}

	public void setCrm(String crm) {
		this.crm = crm;
	}

	
}
