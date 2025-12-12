package com.petfriends.transporte.domain.model.value_object;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public record Endereco(
    @Column(name = "rua", length = 200)
    String rua,
    
    @Column(name = "numero", length = 20)
    String numero,
    
    @Column(name = "complemento", length = 100)
    String complemento,
    
    @Column(name = "cidade", length = 100)
    String cidade,
    
    @Column(name = "estado", length = 2)
    String estado,
    
    @Column(name = "cep", length = 9)
    String cep
) {
    public Endereco {
        if (rua == null || rua.isBlank()) {
            throw new IllegalArgumentException("Rua é obrigatória");
        }
        if (cidade == null || cidade.isBlank()) {
            throw new IllegalArgumentException("Cidade é obrigatória");
        }
        if (estado == null || estado.length() != 2) {
            throw new IllegalArgumentException("Estado deve ter 2 caracteres");
        }
        if (cep == null || !cep.matches("\\d{5}-?\\d{3}")) {
            throw new IllegalArgumentException("CEP inválido");
        }
    }

    public String enderecoCompleto() {
        String comp = (complemento != null && !complemento.isBlank()) ? ", " + complemento : "";
        return String.format("%s, %s%s - %s/%s - CEP: %s", 
            rua, numero, comp, cidade, estado, cep);
    }
}
