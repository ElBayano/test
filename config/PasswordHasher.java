package com.snsolutions.vidaplus.config;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 * Utilitário simples para gerar o hash BCrypt de senhas.
 *
 * Use o hash gerado (o valor que começa com "$2a$10$...")
 * para inserir manualmente no seu banco de dados MySQL
 * nas colunas 'hashSenha' das tabelas Administrador, Profissional ou Paciente.
 *
 * Para executar:
 * 1. Certifique-se de ter a dependência 'spring-security-core' no seu projeto.
 * 2. Execute esta classe como uma aplicação Java (main method).
 */
public class PasswordHasher {

    public static void main(String[] args) {
        // Instancia o encoder BCrypt que o Spring Security usa por padrão.
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        // --------------------------------------------------------
        // DEFINA AS SENHAS QUE VOCÊ DESEJA HASHEAR AQUI:
        // --------------------------------------------------------
        String senhaProf = "profsaude";
        String senhaAdmin = "adm2025";
        String senhaPaciente = "paciente2025";
        // --------------------------------------------------------
        
        System.out.println("--- Geração de Hashes BCrypt ---");
        
        // Geração do Hash para a primeira senha
        String hash1 = encoder.encode(senhaProf);
        System.out.println("\nSenha Original: " + senhaProf);
        System.out.println("HASH BCrypt (COPIE ESTE): " + hash1);
        
        // Geração do Hash para a segunda senha (exemplo)
        String hash2 = encoder.encode(senhaAdmin);
        System.out.println("\nSenha Original: " + senhaAdmin);
        System.out.println("HASH BCrypt (COPIE ESTE): " + hash2);
        // Geração do Hash para a segunda senha (exemplo)
        String hash3 = encoder.encode(senhaAdmin);
        System.out.println("\nSenha Original: " + senhaPaciente);
        System.out.println("HASH BCrypt (COPIE ESTE): " + hash3);
        
        System.out.println("\n--- Fim da Geração ---");
        System.out.println("Insira o HASH BCrypt na coluna 'hashSenha' do seu banco de dados.");
    }
}