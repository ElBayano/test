package com.snsolutions.vidaplus.config;

import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Implementação customizada de PasswordEncoder para logar a senha de entrada e a senha do banco de dados 
 * durante o processo de autenticação, usando o NoOpPasswordEncoder internamente.
 * * ATENÇÃO: Esta classe deve ser usada APENAS para propósitos de DEBUG. 
 * Senhas em texto simples NÃO DEVEM ser logadas em ambientes de produção por motivos de segurança.
 */
// A anotação @SuppressWarnings é necessária, pois NoOpPasswordEncoder é descontinuado.
@SuppressWarnings("deprecation")
public class LoggingPasswordEncoder implements PasswordEncoder {

    // Usa o NoOpPasswordEncoder original internamente para a comparação real
    private final PasswordEncoder delegate = NoOpPasswordEncoder.getInstance();

    @Override
    public String encode(CharSequence rawPassword) {
        // Mantém a função original de NoOpPasswordEncoder.
        return delegate.encode(rawPassword);
    }

    @Override
    public boolean matches(CharSequence rawPassword, String encodedPassword) {
        
        // --- LOG DA SENHA DE ENTRADA (rawPassword) e SENHA DO DB (encodedPassword) ---
        System.out.println("--- DEBUG PASSWORD MATCH ---");
        System.out.println("1. Senha de entrada (RAW): " + rawPassword);
        System.out.println("2. Senha do DB (ENCODED/DB): " + encodedPassword);
        System.out.println("----------------------------");
        
        // Delega a comparação real ao NoOpPasswordEncoder original
        return delegate.matches(rawPassword, encodedPassword);
    }

    @Override
    public boolean upgradeEncoding(String encodedPassword) {
        return delegate.upgradeEncoding(encodedPassword);
    }
}
