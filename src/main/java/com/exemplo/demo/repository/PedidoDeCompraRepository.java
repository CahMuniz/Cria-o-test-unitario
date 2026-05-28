package com.exemplo.demo.repository;

import com.exemplo.demo.model.PedidoDeCompra;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PedidoDeCompraRepository extends MongoRepository<PedidoDeCompra, String> {
}