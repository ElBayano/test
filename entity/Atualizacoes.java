package com.snsolutions.vidaplus.entity;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name= "Atualizacoes")
public class Atualizacoes {
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id", nullable = false, unique = true)
	private Long Id;
	
	@ManyToOne
	@JoinColumn(name ="idProfissional", nullable = false)
	private Profissional profissional;
	@ManyToOne
	@JoinColumn(name ="idPaciente", nullable = false)
	private Paciente paciente;
	
	@OneToOne
	@JoinColumn(name ="idReceita", nullable = true, unique= true)
	private Receita receita;
	
	@Column(name="data", nullable=true, columnDefinition = "DATE")
	@DateTimeFormat(iso= DateTimeFormat.ISO.DATE)
	private LocalDate dataAtualizacao;
	
	@Column(name ="descricao", nullable = true)
	private String descricao;
	
	
	
	public Atualizacoes() {

	}

	public Long getId() {
		return Id;
	}

	public void setId(Long id) {
		Id = id;
	}

	public Profissional getProfissional() {
		return profissional;
	}

	public void setProfissional(Profissional profissional) {
		this.profissional = profissional;
	}

	public Paciente getPaciente() {
		return paciente;
	}

	public void setPaciente(Paciente paciente) {
		this.paciente = paciente;
	}

	public Receita getReceita() {
		return receita;
	}

	public void setReceita(Receita receita) {
		this.receita = receita;
	}

	public LocalDate getDataAtualizacao() {
		return dataAtualizacao;
	}

	public void setDataAtualizacao(LocalDate dataAtualizacao) {
		this.dataAtualizacao = dataAtualizacao;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}
	
	
	
	
}
