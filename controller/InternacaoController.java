package com.snsolutions.vidaplus.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.snsolutions.vidaplus.entity.Internacao;
import com.snsolutions.vidaplus.services.InternacaoService;

@RestController
@RequestMapping("/internacao")

public class InternacaoController extends AbstractCrudController<Internacao, Long> {


    public InternacaoController(InternacaoService internacaoService) {
        super(internacaoService);
    }
    

}