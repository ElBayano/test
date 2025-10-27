package com.snsolutions.vidaplus.services;

import org.springframework.stereotype.Service;

import com.snsolutions.vidaplus.dao.InternacaoDAO;
import com.snsolutions.vidaplus.entity.Internacao;

@Service
public class InternacaoService extends AbstractCrudService<Internacao, Long> {

    public InternacaoService(InternacaoDAO dao) {
        super(dao);
    }
}
