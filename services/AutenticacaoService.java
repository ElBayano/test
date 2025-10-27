package com.snsolutions.vidaplus.services;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.snsolutions.vidaplus.dao.AdministradorDAO;
import com.snsolutions.vidaplus.dao.ProfissionalDAO;
import com.snsolutions.vidaplus.dao.PacienteDAO;

import com.snsolutions.vidaplus.entity.Administrador; // Novo Import necessário
import com.snsolutions.vidaplus.entity.Profissional; // Novo Import necessário
import com.snsolutions.vidaplus.entity.Paciente; // Novo Import necessário
import com.snsolutions.vidaplus.entity.Usuario;
import java.util.Optional; 

@Service
public class AutenticacaoService implements UserDetailsService {

    private final AdministradorDAO administradorDAO;
    private final ProfissionalDAO profissionalDAO;
    private final PacienteDAO pacienteDAO;

    public AutenticacaoService(
        AdministradorDAO administradorDAO,
        ProfissionalDAO profissionalDAO,
        PacienteDAO pacienteDAO) 
    {
        this.administradorDAO = administradorDAO;
        this.profissionalDAO = profissionalDAO;
        this.pacienteDAO = pacienteDAO;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        
        System.out.println("--- DEBUG AUTH ---");
        System.out.println("Tentando carregar usuário com email: " + username);

        // Inicializa o Optional de Usuario
        Optional<Usuario> foundUser = Optional.empty(); 
        
        // 1. Busca em Administrador
        // Faz a busca e converte (cast) o Optional<Administrador> para Optional<Usuario>
        Optional<Administrador> adminUser = administradorDAO.findByEmail(username);
        if (adminUser.isPresent()) {
            foundUser = Optional.of(adminUser.get());
        }

        // Adicionando um print de confirmação após a primeira busca
        System.out.println("Busca em ADMINISTRADOR. Encontrado? " + foundUser.isPresent());


        if (foundUser.isPresent()) {
            System.out.println("USUÁRIO ENCONTRADO como: ADMINISTRADOR");
        } else {
            // 2. Busca em Profissional
            // Faz a busca e converte (cast) o Optional<Profissional> para Optional<Usuario>
            Optional<Profissional> profUser = profissionalDAO.findByEmail(username);
            if (profUser.isPresent()) {
                foundUser = Optional.of(profUser.get());
            }

            System.out.println("Busca em PROFISSIONAL. Encontrado? " + foundUser.isPresent()); 
            if (foundUser.isPresent()) {
                System.out.println("USUÁRIO ENCONTRADO como: PROFISSIONAL");
            } else {
                // 3. Busca em Paciente
                // Faz a busca e converte (cast) o Optional<Paciente> para Optional<Usuario>
                Optional<Paciente> pacUser = pacienteDAO.findByEmail(username);
                if (pacUser.isPresent()) {
                    foundUser = Optional.of(pacUser.get());
                }

                System.out.println("Busca em PACIENTE. Encontrado? " + foundUser.isPresent()); 
                if (foundUser.isPresent()) {
                    System.out.println("USUÁRIO ENCONTRADO como: PACIENTE");
                }
            }
        }
        
        if (foundUser.isEmpty()) {
             System.out.println("NENHUM USUÁRIO ENCONTRADO com este email.");
             // Log de segurança: imprime a senha fictícia usada para evitar time-based attacks
             System.out.println("--- DEBUG PASSWORD MATCH ---");
             // Ocultando a senha de entrada por segurança, embora para o debug local não seja um risco.
             System.out.println("1. Senha de entrada (RAW): [ocultada por segurança]"); 
             System.out.println("2. Senha do DB (ENCODED/DB): userNotFoundPassword"); 
             System.out.println("----------------------------");
             
             throw new UsernameNotFoundException("Usuário ou senha inválidos para: " + username);
        }

        // Se chegou aqui, o usuário foi encontrado (foundUser.get())
        Usuario usuario = foundUser.get();
        
        // Exibe as autoridades que o Spring Security irá usar para Autorização (ROLE_)
        System.out.println("Autoridades carregadas: " + usuario.getAuthorities());
        System.out.println("--- FIM DEBUG AUTH ---\n");
        
        // Retorna o objeto (sua classe Usuario, que implementa UserDetails)
        return usuario;
    }
}