package com.snsolutions.vidaplus.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity // Habilita a segurança web do Spring
@EnableMethodSecurity(securedEnabled = true, prePostEnabled = true) // Habilita anotações como @PreAuthorize
public class SecurityConfiguration {

    // 1. Bean obrigatório para a comparação de senhas em texto simples (sem criptografia).
    // CORRIGIDO: Usando 'new LoggingPasswordEncoder()' em vez de getInstance().
    @SuppressWarnings("deprecation")
    @Bean
    public PasswordEncoder passwordEncoder() {
    	 return new LoggingPasswordEncoder();
    }

    // 2. Bean que configura a cadeia de filtros de segurança (Security Filter Chain)
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        
        http
            // Desabilita o CSRF, pois APIs RESTful usam tokens (Basic Auth) e não dependem de cookies de sessão.
            .csrf(AbstractHttpConfigurer::disable) 
            
            // Habilita a autenticação HTTP Basic, permitindo o uso de "Username:Password" no header Authorization.
            .httpBasic(Customizer.withDefaults())
            
            // Define o gerenciamento de sessão como STATELESS (sem estado). 
            // Cada requisição deve conter as credenciais, ideal para APIs REST.
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.ALWAYS))
            
            // Configuração das Regras de Autorização de Requisições
            .authorizeHttpRequests(authorize -> authorize
                // Exige que todas as requisições estejam autenticadas.
                .anyRequest().authenticated()
            );

        return http.build();
    }
}
