package com.snsolutions.vidaplus.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.snsolutions.vidaplus.entity.Receita;
import com.snsolutions.vidaplus.services.ReceitaService;


import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/receita")
public class ReceitaController extends AbstractCrudController<Receita, Long> {

    public ReceitaController(ReceitaService receitaService) {
        super(receitaService);
    }

    @Override
    @PostMapping
    @PreAuthorize("hasRole('PROFISSIONAL')") 
    public ResponseEntity<Receita> create(@RequestBody Receita entity) {
        return super.create(entity);
    }
    
}