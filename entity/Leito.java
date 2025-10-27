package com.snsolutions.vidaplus.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import com.snsolutions.vidaplus.entity.enums.statusLeito;

@Entity
@Table(name="leito")
public class Leito {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id", nullable = false, unique = true)
	private Long Id;
	
	@Enumerated(EnumType.STRING) 
	@JoinColumn(name = "statusLeito", nullable = false)
	private statusLeito statusLeito;
	
	
	public Leito() {

	}

	public Long getId() {
		return Id;
	}

	public void setId(Long id) {
		Id = id;
	}

	public statusLeito getStatusLeito() {
		return statusLeito;
	}

	public void setStatusLeito(statusLeito statusLeito) {
		this.statusLeito = statusLeito;
	}
	
	
}
