package com.petfriends.almoxarifado.infrastructure.messaging.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PedidoEventDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long pedidoId;

    private Long clienteId;

    private String status;

    private String tipoEvento;

    private List<ItemPedidoDTO> itens;

    private LocalDateTime dataEvento;

    private EnderecoDTO enderecoEntrega;
}
