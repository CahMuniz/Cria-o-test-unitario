package com.exemplo.demo.controller;

import com.exemplo.demo.model.PedidoDeCompra;
import com.exemplo.demo.service.PedidoDeCompraService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoDeCompraController {

    private final PedidoDeCompraService service;

    public PedidoDeCompraController(PedidoDeCompraService service) {
        this.service = service;
    }

    @PostMapping
    public PedidoDeCompra salvar(@RequestBody PedidoDeCompra pedido) {
        return service.salvar(pedido);
    }

    @GetMapping
    public List<PedidoDeCompra> listar() {
        return service.listar();
    }
}