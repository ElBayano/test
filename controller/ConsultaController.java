package com.snsolutions.vidaplus.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.snsolutions.vidaplus.entity.Consulta;
import com.snsolutions.vidaplus.services.ConsultaService;

@RestController
@RequestMapping("/consulta")

public class ConsultaController extends AbstractCrudController<Consulta, Long> {

    public ConsultaController(ConsultaService consultaService) {
        super(consultaService);
    }
    

}