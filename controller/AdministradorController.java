package com.snsolutions.vidaplus.controller;


import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.snsolutions.vidaplus.entity.Administrador;
import com.snsolutions.vidaplus.services.AdministradorService;

@RequestMapping("/adm")
@RestController
public class AdministradorController extends AbstractCrudController<Administrador, Long> {
	
	public AdministradorController(AdministradorService administradorService) {
		super(administradorService);
	}



	@PostMapping("/agendar")
	public Long agendarConsulta() {
		return null;
	}

}