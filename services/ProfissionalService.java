package com.snsolutions.vidaplus.services;

import org.springframework.stereotype.Service;

import com.snsolutions.vidaplus.dao.ProfissionalDAO;
import com.snsolutions.vidaplus.entity.Profissional;

@Service
public class ProfissionalService extends AbstractCrudService<Profissional, Long> {

    public ProfissionalService(ProfissionalDAO dao) {
        super(dao);
    }
}
