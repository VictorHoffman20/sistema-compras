package com.projetocompras.sistemacompras.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Transient; // ESSENCIAL: Ignora este campo para o JPA
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Classe base que representa um Pedido no sistema.
 * É estendida por PedidoComum e PedidoExpresso (Factory).
 * Anotada como @Entity para persistência básica com Spring Data JPA.
 */
@Entity // 1. Define esta classe como uma entidade de banco de dados
public class Pedido {

    @Id // 2. Define o campo como chave primária
    @GeneratedValue(strategy = GenerationType.IDENTITY) // 3. Gera o ID automaticamente (auto-incremento)
    private Integer id;

    private Date dataCriacao;
    private StatusPedido status;

    // 4. CORREÇÃO CRÍTICA: O JPA irá ignorar o campo 'itens',
    // prevenindo o erro de mapeamento, pois ItemPedido não é uma @Entity.
    @Transient
    private List<ItemPedido> itens;

    // CAMPOS NECESSÁRIOS PARA O ADAPTER
    private String enderecoEntrega;
    private String codigoRastreio;

    public Pedido() {
        this.dataCriacao = new Date();
        this.status = StatusPedido.NOVO;
        this.itens = new ArrayList<>();
    }

    /**
     * Calcula o valor total bruto do pedido.
     */
    public double calcularTotalBruto() {
        if (itens == null) return 0.0;
        // Simula um cálculo com base na lista de itens temporária
        return itens.stream()
                .mapToDouble(item -> item.getProduto().getPreco() * item.getQuantidade())
                .sum();
    }

    // --- Getters e Setters ---

    // Métodos para JPA e Controller
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Date getDataCriacao() { return dataCriacao; }
    public StatusPedido getStatus() { return status; }
    public void setStatus(StatusPedido status) { this.status = status; }

    // Métodos para Factory (e cálculo)
    public List<ItemPedido> getItens() { return itens; }
    public void setItens(List<ItemPedido> itens) { this.itens = itens; }

    // Métodos para Adapter
    public String getEnderecoEntrega() { return enderecoEntrega; }
    public void setEnderecoEntrega(String enderecoEntrega) { this.enderecoEntrega = enderecoEntrega; }
    public String getCodigoRastreio() { return codigoRastreio; }
    public void setCodigoRastreio(String codigoRastreio) { this.codigoRastreio = codigoRastreio; }

    // Nota: O setter para dataCriacao não é estritamente necessário
}