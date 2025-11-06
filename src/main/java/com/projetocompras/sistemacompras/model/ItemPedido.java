package com.projetocompras.sistemacompras.model;

public class ItemPedido {

    // Campo produto, que usa a classe Produto (também no pacote model)
    private Produto produto;

    // Campo quantidade
    private int quantidade;

    // Construtor padrão (necessário para a serialização/desserialização JSON)
    public ItemPedido() {}

    // Construtor completo
    public ItemPedido(Produto produto, int quantidade) {
        this.produto = produto;
        this.quantidade = quantidade;
    }

    // --- Getters e Setters ---

    // ESSENCIAL para a lógica em Pedido.java::calcularTotalBruto()
    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    // ESSENCIAL para a lógica em Pedido.java::calcularTotalBruto()
    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }
}