package com.exemplo.demo.service;

import com.exemplo.demo.model.PedidoDeCompraEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class PedidoDeCompraProducer {

    private final KafkaTemplate<String, PedidoDeCompraEvent> kafkaTemplate;

    public PedidoDeCompraProducer(KafkaTemplate<String, PedidoDeCompraEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void enviar(PedidoDeCompraEvent evento) {
        kafkaTemplate.send("pedido-criado", evento.getIdPedido(), evento);
    }
}