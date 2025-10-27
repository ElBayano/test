package com.snsolutions.vidaplus.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.snsolutions.vidaplus.entity.Leito;
import com.snsolutions.vidaplus.services.LeitoService;


@RestController
@RequestMapping("/leito")

public class LeitoController extends AbstractCrudController<Leito, Long> {


    public LeitoController(LeitoService leitoService) {
        super(leitoService);
    }

}