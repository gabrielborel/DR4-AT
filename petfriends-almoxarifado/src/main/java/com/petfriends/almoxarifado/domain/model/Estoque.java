package com.petfriends.almoxarifado.domain.model;

import com.petfriends.almoxarifado.domain.model.value_object.QuantidadeProduto;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "estoque")
@Getter
@NoArgsConstructor
public class Estoque {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "produto_id", nullable = false, unique = true)
    private String produtoId;

    @Embedded
    private QuantidadeProduto quantidade;

    @Embedded
    @AttributeOverride(name = "valor", column = @Column(name = "quantidade_reservada"))
    private QuantidadeProduto quantidadeReservada;

    public Estoque(String produtoId, Integer quantidadeInicial) {
        if (produtoId == null || produtoId.isBlank()) {
            throw new IllegalArgumentException("Produto ID é obrigatório");
        }
        this.produtoId = produtoId;
        this.quantidade = new QuantidadeProduto(quantidadeInicial);
        this.quantidadeReservada = new QuantidadeProduto(0);
    }

    public void adicionar(Integer valor) {
        this.quantidade = this.quantidade.adicionar(valor);
    }

    public void remover(Integer valor) {
        int disponivelParaRemocao = this.quantidade.valor() - this.quantidadeReservada.valor();
        if (valor > disponivelParaRemocao) {
            throw new IllegalArgumentException("Quantidade disponível insuficiente para remoção");
        }
        this.quantidade = this.quantidade.subtrair(valor);
    }

    public void reservar(Integer valor) {
        int disponivelParaReserva = this.quantidade.valor() - this.quantidadeReservada.valor();
        if (valor > disponivelParaReserva) {
            throw new IllegalArgumentException("Quantidade disponível insuficiente para reserva");
        }
        this.quantidadeReservada = this.quantidadeReservada.adicionar(valor);
    }

    public void liberar(Integer valor) {
        if (valor > this.quantidadeReservada.valor()) {
            throw new IllegalArgumentException("Quantidade a liberar maior que a reservada");
        }
        this.quantidadeReservada = this.quantidadeReservada.subtrair(valor);
        this.quantidade = this.quantidade.subtrair(valor);
    }

    public Integer quantidadeDisponivel() {
        return this.quantidade.valor() - this.quantidadeReservada.valor();
    }

    public boolean temEstoqueBaixo(Integer limite) {
        return quantidadeDisponivel() < limite;
    }
}
