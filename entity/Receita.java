package com.snsolutions.vidaplus.entity;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.CascadeType;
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
@Table(name="Receita")
public class Receita {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	private Long Id;
	
	@Column (name="descricao", nullable = false)
	private String descricao;
	
	@ManyToOne
	@JoinColumn (name="idProfissional", nullable = false)
	private Profissional profissional;
	
	@Column(name="data", nullable=true, columnDefinition = "DATE")
	@DateTimeFormat(iso= DateTimeFormat.ISO.DATE)
	private LocalDate data;

	
	

	public Receita() {

	}
	
	public Receita(Long id, String descricao, Profissional profissional, LocalDate data) {
		super();
		Id = id;
		this.descricao = descricao;
		this.profissional = profissional;
		this.data = data;
	}



	public Long getId() {
		return Id;
	}



	public void setId(Long id) {
		Id = id;
	}



	public String getDescricao() {
		return descricao;
	}



	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}



	public Profissional getProfissional() {
		return profissional;
	}



	public void setProfissional(Profissional profissional) {
		this.profissional = profissional;
	}



	public LocalDate getData() {
		return data;
	}



	public void setData(LocalDate data) {
		this.data = data;
	}



	
}
