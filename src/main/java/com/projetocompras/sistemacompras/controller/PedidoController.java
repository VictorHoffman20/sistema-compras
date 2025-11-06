package com.projetocompras.sistemacompras.controller;

import com.projetocompras.sistemacompras.model.Pedido;
import com.projetocompras.sistemacompras.service.PedidoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController // Define a classe como um controlador REST
@RequestMapping("/pedidos") // Define o prefixo da URL para todos os métodos
public class PedidoController {

    private final PedidoService pedidoService;

    /**
     * Injeção de dependência: O Spring injeta a instância de PedidoService.
     */
    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    // Endpoint POST /pedidos
    @PostMapping
    public ResponseEntity<Pedido> criarPedido(@RequestBody PedidoRequest request) {
        try {
            // Delega a lógica de criação (Factory, Singleton, Adapter) ao Service
            Pedido novoPedido = pedidoService.criarEProcessar(request);

            // Retorna o objeto Pedido criado com status 201 CREATED
            return ResponseEntity.status(HttpStatus.CREATED).body(novoPedido);
        } catch (IllegalArgumentException e) {
            // Trata erros de tipo de pedido inválido
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    // Endpoint GET /pedidos/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Pedido> getPedido(@PathVariable Integer id) {
        // Delega a busca ao Service
        Pedido pedido = pedidoService.buscarPorId(id);

        if (pedido != null) {
            // Retorna o pedido encontrado com status 200 OK
            return ResponseEntity.ok(pedido);
        } else {
            // Retorna status 404 NOT FOUND
            return ResponseEntity.notFound().build();
        }
    }
}