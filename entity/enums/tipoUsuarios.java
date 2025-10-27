package com.snsolutions.vidaplus.entity.enums;

// IMPORTANTE: Se o nome do seu pacote de Enums for diferente, ajuste a linha acima.
public enum tipoUsuarios {
    ADMINISTRADOR,
    PROFISSIONAL,
    PACIENTE;

    /**
     * Retorna a Role no formato exigido pelo Spring Security.
     * Ex: "ROLE_ADMINISTRADOR"
     */
    public String getRole() {
        // A chave é usar o prefixo "ROLE_"
        return "ROLE_" + this.name();
    }
}
