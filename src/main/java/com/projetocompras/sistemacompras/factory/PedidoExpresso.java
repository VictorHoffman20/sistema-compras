package com.projetocompras.sistemacompras.factory;

import com.projetocompras.sistemacompras.adapter.ILogistica;
import com.projetocompras.sistemacompras.config.ConfiguracaoSistema;
import com.projetocompras.sistemacompras.model.Pedido;
import com.projetocompras.sistemacompras.model.StatusPedido;

/**
 * Classe concreta criada pela PedidoFactory. Contém a lógica para pedidos expressos.
 */
public class PedidoExpresso extends Pedido implements IPedido {

    @Override
    public void processarPedido(ILogistica logistica, ConfiguracaoSistema config) {
        // 1. Lógica de Negócio (Comportamento diferente: ignora o desconto global)
        double totalBruto = calcularTotalBruto();

        System.out.println("-> Pedido Expresso (ID: " + getId() + ") processado.");
        System.out.println("   Prioridade máxima. Sem desconto global. Total: R$" + String.format("%.2f", totalBruto));

        // 2. Envio (Utiliza o Adapter)
        logistica.enviar(this);

        // 3. Atualiza status
        this.setStatus(StatusPedido.EM_PROCESSAMENTO);
    }
}
