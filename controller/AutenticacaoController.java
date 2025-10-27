package com.snsolutions.vidaplus.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.snsolutions.vidaplus.entity.Usuario;

@RestController
@RequestMapping("/autenticacao")
public class AutenticacaoController {
    
    // Este endpoint NÃO FAZ o login. 
    // Ele apenas confirma que o login Basic Auth 
    // já ocorreu (na requisição) e retorna os dados do usuário.
    @GetMapping("/me")
    public Usuario getAuthenticatedUser(@AuthenticationPrincipal Usuario usuario) {
        // O Spring Security injeta o objeto Usuario (que implementa UserDetails) 
        // retornado pelo AutenticacaoService, diretamente no parâmetro.
        return usuario; 
    }
}