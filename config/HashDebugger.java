package com.snsolutions.vidaplus.config;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class HashDebugger { 
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        
        // 1. COLE O HASH REAL DO SEU BANCO AQUI:
        String hashDoBanco = "$2a$12$oZIL.SbtFVFc0Vf5uaU3O.BD/Nu0nWZeeNnzExDLwbSAIs5O1NT3y"; 
        
        // 2. COLOQUE A SENHA SIMPLES QUE VOCÊ DIGITOU NO POSTMAN:
        String senhaDigitadaNoPostman = "profsaude"; 

        boolean matches = encoder.matches(senhaDigitadaNoPostman, hashDoBanco);
        
        System.out.println("-------------------------------------");
        System.out.println("Senha do Postman: " + senhaDigitadaNoPostman);
        System.out.println("Hash do Banco: " + hashDoBanco);
        System.out.println("A senha do Postman corresponde ao Hash do DB? " + matches);
        System.out.println("-------------------------------------");
    }
}