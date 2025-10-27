package com.snsolutions.vidaplus.services;

import org.springframework.stereotype.Service;

import com.snsolutions.vidaplus.dao.AdministradorDAO;
import com.snsolutions.vidaplus.entity.Administrador;

@Service
public class AdministradorService extends AbstractCrudService<Administrador, Long> {

    public AdministradorService(AdministradorDAO dao) {
        super(dao);
    }
}
