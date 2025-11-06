package com.projetocompras.sistemacompras.factory;

import com.projetocompras.sistemacompras.model.TipoPedido;
import org.springframework.stereotype.Component;

@Component // Indica ao Spring que esta classe é um componente gerenciável e pode ser injetada
public class PedidoFactory {

    /**
     * Método da Fábrica que retorna a implementação correta de IPedido
     * com base no TipoPedido fornecido.
     *
     * @param tipo O tipo de pedido (COMUM ou EXPRESSO).
     * @return Uma nova instância de PedidoComum ou PedidoExpresso.
     */
    public IPedido criarPedido(TipoPedido tipo) {
        switch (tipo) {
            case COMUM:
                return new PedidoComum();
            case EXPRESSO:
                return new PedidoExpresso();
            default:
                throw new IllegalArgumentException("Tipo de pedido inválido: " + tipo);
        }
    }
}
