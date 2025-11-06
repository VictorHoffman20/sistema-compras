package com.projetocompras.sistemacompras.adapter;

import com.projetocompras.sistemacompras.model.Pedido;

/**
 * Interface que representa o novo contrato de logística que o PedidoService espera.
 * Espera um objeto Pedido completo como parâmetro.
 */
public interface ILogistica {

    /**
     * Envia o pedido usando o novo contrato (passando o objeto Pedido).
     * @param pedido O objeto Pedido a ser enviado.
     */
    void enviar(Pedido pedido);
}
