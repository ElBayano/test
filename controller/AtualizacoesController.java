package com.snsolutions.vidaplus.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.snsolutions.vidaplus.entity.Atualizacoes;
import com.snsolutions.vidaplus.services.AtualizacoesService;


@RestController
@RequestMapping("/atualizacoes")

public class AtualizacoesController extends AbstractCrudController<Atualizacoes, Long> {


    public AtualizacoesController(AtualizacoesService atualizacoesService) {
        super(atualizacoesService);
    }
}