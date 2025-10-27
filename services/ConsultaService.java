package com.snsolutions.vidaplus.services;

import org.springframework.stereotype.Service;

import com.snsolutions.vidaplus.dao.ConsultaDAO;
import com.snsolutions.vidaplus.entity.Consulta;

@Service
public class ConsultaService extends AbstractCrudService<Consulta, Long> {


    public ConsultaService(ConsultaDAO dao) {
        super(dao);
    }
    

}
