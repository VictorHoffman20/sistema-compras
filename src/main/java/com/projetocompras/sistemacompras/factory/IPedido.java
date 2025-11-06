package com.projetocompras.sistemacompras.factory;

import com.projetocompras.sistemacompras.adapter.ILogistica;
import com.projetocompras.sistemacompras.config.ConfiguracaoSistema;

/**
 * Interface que define o método de processamento que será implementado
 * por PedidoComum e PedidoExpresso.
 */
public interface IPedido {

    /**
     * Contém a lógica de negócio específica de cada tipo de pedido.
     * Deve utilizar o LogisticaAdapter (via ILogistica) e o ConfiguracaoSistema (Singleton).
     */
    void processarPedido(ILogistica logistica, ConfiguracaoSistema config);
}