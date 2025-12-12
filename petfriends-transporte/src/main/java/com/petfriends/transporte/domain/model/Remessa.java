package com.petfriends.transporte.domain.model;

import com.petfriends.transporte.domain.model.value_object.Endereco;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "remessa")
@Getter
@NoArgsConstructor
public class Remessa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "numero_rastreio", nullable = false, unique = true)
    private String numeroRastreio;

    @Embedded
    private Endereco endereco;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private StatusRemessa status;

    @Column(name = "data_envio")
    private LocalDateTime dataEnvio;

    @Column(name = "data_entrega")
    private LocalDateTime dataEntrega;

    public Remessa(String numeroRastreio, Endereco endereco) {
        if (numeroRastreio == null || numeroRastreio.isBlank()) {
            throw new IllegalArgumentException("Número de rastreio é obrigatório");
        }
        if (endereco == null) {
            throw new IllegalArgumentException("Endereço é obrigatório");
        }
        this.numeroRastreio = numeroRastreio;
        this.endereco = endereco;
        this.status = StatusRemessa.AGENDADO;
    }

    public void iniciar() {
        if (this.status != StatusRemessa.AGENDADO) {
            throw new IllegalStateException("Remessa só pode ser iniciada se estiver agendada");
        }
        this.status = StatusRemessa.EM_ROTA;
        this.dataEnvio = LocalDateTime.now();
    }

    public void entregar() {
        if (this.status != StatusRemessa.EM_ROTA) {
            throw new IllegalStateException("Remessa só pode ser entregue se estiver em rota");
        }
        this.status = StatusRemessa.ENTREGUE;
        this.dataEntrega = LocalDateTime.now();
    }

    public void devolver() {
        if (this.status != StatusRemessa.EM_ROTA) {
            throw new IllegalStateException("Remessa só pode ser devolvida se estiver em rota");
        }
        this.status = StatusRemessa.DEVOLVIDO;
        this.dataEntrega = LocalDateTime.now();
    }

    public boolean foiEntregue() {
        return this.status == StatusRemessa.ENTREGUE;
    }

    public boolean emTransito() {
        return this.status == StatusRemessa.EM_ROTA;
    }
}
