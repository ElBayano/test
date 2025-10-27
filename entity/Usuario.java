package com.snsolutions.vidaplus.entity;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.snsolutions.vidaplus.entity.enums.tipoUsuarios;

import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;

@MappedSuperclass
public abstract class Usuario implements Serializable, UserDetails {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id", nullable = false, unique = true)
	private Long id;

	@Column(name = "nome", nullable = false)
	private String nome;
	@Column(name = "cpf", nullable = false, unique = true)
	private String cpf;

	@Column(name = "dataNascimento", nullable = false, columnDefinition = "DATE")
	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
	private Date dataNascimento;

	@Column(name = "email", nullable = false, unique = true)
	private String email;

	// O Spring Security espera que este campo contenha a senha (hash ou texto simples com prefixo)
	@Column(name = "senha", nullable = false)
	private String hashSenha;

	@Enumerated(EnumType.STRING)
	@Column(name = "tipoUsuario", nullable = false)
	private tipoUsuarios tipoUsuario;

	// Construtor padrão exigido pelo JPA
	public Usuario() {
	}

	
	public Usuario(Long id, String nome, String cpf, Date dataNascimento, String email, String hashSenha,
			tipoUsuarios tipoUsuario) {
		this.id = id;
		this.nome = nome;
		this.cpf = cpf;
		this.dataNascimento = dataNascimento;
		this.email = email;
		// Chama o setter, que agora adiciona o prefixo {noop}
		this.setHashSenha(hashSenha); 
		this.tipoUsuario = tipoUsuario;
	}
	
	
	
	// Implementação UserDetails (usada pelo Spring Security)
	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return List.of(new SimpleGrantedAuthority(this.tipoUsuario.getRole()));
	}

	@Override
	public String getPassword() {
		// Retorna a senha como está no DB (com o prefixo {noop})
		return this.hashSenha; 
	}

	@Override
	public String getUsername() {
		return this.email;
	}


	// Métodos da interface UserDetails
	@Override public boolean isAccountNonExpired() { return true; }
	@Override public boolean isAccountNonLocked() { return true; }
	@Override public boolean isCredentialsNonExpired() { return true; }
	@Override public boolean isEnabled() { return true; }

	
	// --- Getters e Setters ---

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public Date getDataNascimento() {
		return dataNascimento;
	}

	public void setDataNascimento(Date dataNascimento) {
		this.dataNascimento = dataNascimento;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
	
	public String getHashSenha() {
		return hashSenha;
	}

	// *******************************************************************
	// MÉTODO CORRIGIDO: Adiciona o prefixo {noop} se a senha não o tiver.
	// *******************************************************************
	public void setHashSenha(String hashSenha) {
		// Apenas adiciona o prefixo se ele ainda não estiver presente
		if (hashSenha != null && !hashSenha.startsWith("{noop}")) {
			this.hashSenha = "{noop}" + hashSenha;
			System.out.println("DEBUG: Senha prefixada com {noop} para debug.");
		} else {
			this.hashSenha = hashSenha;
		}
	}
	
	public tipoUsuarios getTipoUsuario() {
		return tipoUsuario;
	}

	public void setTipoUsuario(tipoUsuarios tipoUsuario) {
		this.tipoUsuario = tipoUsuario;
	}

}