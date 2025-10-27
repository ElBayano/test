package com.snsolutions.vidaplus.services;

import org.springframework.stereotype.Service;

import com.snsolutions.vidaplus.dao.AtualizacoesDAO;
import com.snsolutions.vidaplus.entity.Atualizacoes;

@Service
public class AtualizacoesService extends AbstractCrudService<Atualizacoes, Long> {
    public AtualizacoesService(AtualizacoesDAO dao) {
        super(dao);
    }
}