package com.snsolutions.vidaplus.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.snsolutions.vidaplus.entity.Prontuario;
import com.snsolutions.vidaplus.services.ProntuarioService;

@RestController
@RequestMapping("/prontuario")
public class ProntuarioController extends AbstractCrudController<Prontuario, Long> {

    public ProntuarioController(ProntuarioService prontuarioService) {
        super(prontuarioService);
    }

}