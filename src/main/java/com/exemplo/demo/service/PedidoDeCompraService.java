package com.exemplo.demo.service;


import com.exemplo.demo.model.PedidoDeCompra;
import com.exemplo.demo.model.PedidoDeCompraEvent;
import com.exemplo.demo.repository.PedidoDeCompraRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidoDeCompraService {

    private final PedidoDeCompraRepository repository;

    private final PedidoDeCompraProducer producer;

    public PedidoDeCompraService(PedidoDeCompraRepository repository, PedidoDeCompraProducer producer) {
        this.repository = repository;
        this.producer = producer;
    }
    public PedidoDeCompra salvar(PedidoDeCompra pedido) {

        if (pedido.getFornecedor() == null || pedido.getFornecedor().isBlank()) {
            throw new RuntimeException("Fornecedor obrigatório");
        }

        if (pedido.getItens() == null || pedido.getItens().isEmpty()) {
            throw new RuntimeException("Pedido deve ter itens");
        }

        PedidoDeCompra pedidoSalvo = repository.save(pedido);

        PedidoDeCompraEvent evento = new PedidoDeCompraEvent();
        evento.setIdPedido(pedidoSalvo.getId());
        evento.setFornecedor(pedidoSalvo.getFornecedor());
        evento.setTotal(pedidoSalvo.getTotal());

        producer.enviar(evento);

        return pedidoSalvo;

    }

    public List<PedidoDeCompra> listar() {
        return repository.findAll();
    }
}