package com.petfriends.almoxarifado.infrastructure.messaging.listener;

import com.petfriends.almoxarifado.infrastructure.messaging.dto.PedidoEventDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class PedidoEventListener {

    @RabbitListener(queues = "${almoxarifado.queue.pedidos}")
    public void handlePedidoEvent(PedidoEventDTO pedidoEvent) {
        log.info("Evento recebido - Pedido: {}, Tipo: {}", pedidoEvent.getPedidoId(), pedidoEvent.getTipoEvento());

        switch (pedidoEvent.getTipoEvento()) {
            case "PEDIDO_CRIADO" -> processarPedidoCriado(pedidoEvent);
            case "PEDIDO_CONFIRMADO" -> processarPedidoConfirmado(pedidoEvent);
            case "PEDIDO_CANCELADO" -> processarPedidoCancelado(pedidoEvent);
            default -> log.warn("Tipo de evento desconhecido: {}", pedidoEvent.getTipoEvento());
        }
    }

    private void processarPedidoCriado(PedidoEventDTO pedidoEvent) {
        log.info("Verificando estoque para pedido {}", pedidoEvent.getPedidoId());
    }

    private void processarPedidoConfirmado(PedidoEventDTO pedidoEvent) {
        log.info("Reservando estoque para pedido {}", pedidoEvent.getPedidoId());
    }

    private void processarPedidoCancelado(PedidoEventDTO pedidoEvent) {
        log.info("Liberando estoque do pedido {}", pedidoEvent.getPedidoId());
    }
}
