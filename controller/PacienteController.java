package com.snsolutions.vidaplus.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;

import com.snsolutions.vidaplus.entity.Paciente;
import com.snsolutions.vidaplus.services.PacienteService;

@RestController
@RequestMapping("/paciente")
public class PacienteController extends AbstractCrudController<Paciente, Long> {
	
	public PacienteController(PacienteService pacienteService){
		super(pacienteService); 
	}
	
	@PostMapping("/agendar")
	public Long agendarConsulta() {
		return null;
	}
}