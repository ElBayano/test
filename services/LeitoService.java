package com.snsolutions.vidaplus.services;

import org.springframework.stereotype.Service;

import com.snsolutions.vidaplus.dao.LeitoDAO;
import com.snsolutions.vidaplus.entity.Leito;

@Service
public class LeitoService extends AbstractCrudService<Leito, Long> {

    public LeitoService(LeitoDAO dao) {
        super(dao);
    }
    

}
