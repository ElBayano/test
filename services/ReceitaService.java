package com.snsolutions.vidaplus.services;

import org.springframework.stereotype.Service;

import com.snsolutions.vidaplus.dao.ReceitaDAO;
import com.snsolutions.vidaplus.entity.Receita;

@Service
public class ReceitaService extends AbstractCrudService<Receita, Long> {

    public ReceitaService(ReceitaDAO dao) {
        super(dao);
    }
}
