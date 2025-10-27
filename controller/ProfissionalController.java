package com.snsolutions.vidaplus.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;

import com.snsolutions.vidaplus.entity.Profissional;
import com.snsolutions.vidaplus.services.ProfissionalService;

@RestController
@RequestMapping("/profissional")
public class ProfissionalController extends AbstractCrudController<Profissional, Long> {

	public ProfissionalController(ProfissionalService profissionalService) {
		super(profissionalService);
	}

	@PostMapping("/agendar")
	public Long agendarConsulta() {
		return null;
	}
}