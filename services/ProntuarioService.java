package com.snsolutions.vidaplus.services;

import org.springframework.stereotype.Service;

import com.snsolutions.vidaplus.dao.ProntuarioDAO;
import com.snsolutions.vidaplus.entity.Prontuario;

@Service
public class ProntuarioService extends AbstractCrudService<Prontuario, Long> {

    public ProntuarioService(ProntuarioDAO dao) {
        super(dao);
    }
}
