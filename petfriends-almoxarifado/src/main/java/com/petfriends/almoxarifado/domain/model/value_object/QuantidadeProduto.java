package com.petfriends.almoxarifado.domain.model.value_object;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public record QuantidadeProduto(
    @Column(name = "quantidade", nullable = false)
    Integer valor
) {
    public QuantidadeProduto {
        if (valor == null || valor < 0) {
            throw new IllegalArgumentException("Quantidade não pode ser negativa");
        }
    }

    public QuantidadeProduto adicionar(Integer quantidade) {
        if (quantidade == null || quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade a adicionar deve ser positiva");
        }
        return new QuantidadeProduto(this.valor + quantidade);
    }

    public QuantidadeProduto subtrair(Integer quantidade) {
        if (quantidade == null || quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade a subtrair deve ser positiva");
        }
        if (this.valor < quantidade) {
            throw new IllegalArgumentException("Quantidade insuficiente para subtração");
        }
        return new QuantidadeProduto(this.valor - quantidade);
    }

    public boolean ehMenorQue(Integer limite) {
        return this.valor < limite;
    }
}