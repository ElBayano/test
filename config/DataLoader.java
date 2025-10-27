package com.snsolutions.vidaplus.config;

import com.snsolutions.vidaplus.dao.AdministradorDAO;
import com.snsolutions.vidaplus.entity.Administrador;
import com.snsolutions.vidaplus.entity.enums.tipoUsuarios;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Date;
import java.text.SimpleDateFormat;
import java.util.Optional;

// Esta classe é executada uma vez após o Spring Boot iniciar,
// garantindo que os dados iniciais, como o usuário Administrador, estejam no DB.
@Configuration
public class DataLoader implements CommandLineRunner {

    private final AdministradorDAO administradorDAO;
    private final PasswordEncoder passwordEncoder;

    /**
     * Construtor que recebe o AdministradorDAO e o PasswordEncoder via injeção.
     * * NOTA IMPORTANTE: Para que isso funcione, você deve ter um bean PasswordEncoder
     * configurado em sua classe de configuração de segurança.
     */
    public DataLoader(AdministradorDAO administradorDAO, PasswordEncoder passwordEncoder) {
        this.administradorDAO = administradorDAO;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        final String emailAdmin = "joao.adm@vidaplus.com";
        
        // 1. Verifica se o usuário Administrador já existe
        Optional<Administrador> existingAdmin = administradorDAO.findByEmail(emailAdmin);

        if (existingAdmin.isEmpty()) {
            System.out.println("--- DADOS INICIAIS ---");
            System.out.println("Inserindo usuário Administrador inicial...");

            // Formatação da data (ajustada para o formato Date da sua entidade)
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
            Date dataNascimento = dateFormat.parse("1980-05-15");

            // Codifica a senha antes de salvar. A senha 'adm2025' é codificada.
            String senhaCodificada = passwordEncoder.encode("adm2025");

            // Cria o novo Administrador. O ID é null para que o JPA o gere.
            Administrador novoAdmin = new Administrador(
                null, // ID será gerado pelo DB
                "João Administrador",
                "111.111.111-11",
                dataNascimento,
                emailAdmin,
                senhaCodificada
            );

            // 2. Salva no banco de dados
            administradorDAO.save(novoAdmin);
            
            System.out.println("Administrador '" + emailAdmin + "' inserido com sucesso (Senha codificada).");
            System.out.println("Lembre-se: use 'adm2025' para o login.");
            System.out.println("--- FIM DADOS INICIAIS ---");
            
        } else {
            // Isso garante que o log de debug não continue poluindo o console.
            System.out.println("Administrador '" + emailAdmin + "' já existe no banco de dados. Ignorando a inserção inicial.");
        }
    }
}
