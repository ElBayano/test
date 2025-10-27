package com.snsolutions.vidaplus.services;

import org.springframework.stereotype.Service;

import com.snsolutions.vidaplus.dao.PacienteDAO;
import com.snsolutions.vidaplus.entity.Paciente;


@Service
public class PacienteService extends AbstractCrudService<Paciente, Long> {

    public PacienteService(PacienteDAO dao) {
        super(dao);
    }

}
