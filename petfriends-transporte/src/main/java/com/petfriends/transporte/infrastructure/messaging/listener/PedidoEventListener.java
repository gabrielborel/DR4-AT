package com.petfriends.transporte.infrastructure.messaging.listener;

import com.petfriends.transporte.infrastructure.messaging.dto.PedidoEventDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class PedidoEventListener {

    @RabbitListener(queues = "${transporte.queue.pedidos}")
    public void handlePedidoEvent(PedidoEventDTO pedidoEvent) {
        log.info("Evento recebido - Pedido: {}, Tipo: {}", pedidoEvent.getPedidoId(), pedidoEvent.getTipoEvento());

        switch (pedidoEvent.getTipoEvento()) {
            case "PEDIDO_ENVIADO" -> processarPedidoEnviado(pedidoEvent);
            case "PEDIDO_ENTREGUE" -> processarPedidoEntregue(pedidoEvent);
            case "PEDIDO_CANCELADO" -> processarPedidoCancelado(pedidoEvent);
            default -> log.warn("Tipo de evento desconhecido: {}", pedidoEvent.getTipoEvento());
        }
    }

    private void processarPedidoEnviado(PedidoEventDTO pedidoEvent) {
        log.info("Criando remessa para pedido {}", pedidoEvent.getPedidoId());
    }

    private void processarPedidoEntregue(PedidoEventDTO pedidoEvent) {
        log.info("Atualizando remessa do pedido {} para ENTREGUE", pedidoEvent.getPedidoId());
    }

    private void processarPedidoCancelado(PedidoEventDTO pedidoEvent) {
        log.info("Cancelando remessa do pedido {}", pedidoEvent.getPedidoId());
    }
}
