package com.projetocompras.sistemacompras.controller;

import com.projetocompras.sistemacompras.model.ItemPedido;
import com.projetocompras.sistemacompras.model.TipoPedido;
import java.util.List;

/**
 * DTO (Data Transfer Object) para receber a requisição JSON do cliente.
 * Contém apenas os dados de entrada necessários para criar e processar um pedido.
 */
public class PedidoRequest {

    // Dados para o corpo do pedido
    private List<ItemPedido> itens;

    // Campo para a Factory decidir a implementação
    private TipoPedido tipo;

    // Campo necessário para o Adapter
    private String enderecoEntrega;

    // Construtor padrão (necessário para serialização JSON)
    public PedidoRequest() {}

    // Getters e Setters
    public List<ItemPedido> getItens() {
        return itens;
    }

    public void setItens(List<ItemPedido> itens) {
        this.itens = itens;
    }

    public TipoPedido getTipo() {
        return tipo;
    }

    public void setTipo(TipoPedido tipo) {
        this.tipo = tipo;
    }

    public String getEnderecoEntrega() {
        return enderecoEntrega;
    }

    public void setEnderecoEntrega(String enderecoEntrega) {
        this.enderecoEntrega = enderecoEntrega;
    }
}
