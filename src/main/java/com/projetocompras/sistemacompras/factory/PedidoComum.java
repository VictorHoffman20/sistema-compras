package com.projetocompras.sistemacompras.factory;

import com.projetocompras.sistemacompras.adapter.ILogistica;
import com.projetocompras.sistemacompras.config.ConfiguracaoSistema;
import com.projetocompras.sistemacompras.model.Pedido;
import com.projetocompras.sistemacompras.model.StatusPedido;

/**
 * Classe concreta criada pela PedidoFactory. Contém a lógica para pedidos comuns.
 */
public class PedidoComum extends Pedido implements IPedido {

    @Override
    public void processarPedido(ILogistica logistica, ConfiguracaoSistema config) {
        // 1. Lógica de Negócio (Utiliza o Singleton para o desconto)
        double totalBruto = calcularTotalBruto();
        double desconto = totalBruto * config.getTaxaDescontoGlobal();
        double totalLiquido = totalBruto - desconto;

        System.out.println("-> Pedido Comum (ID: " + getId() + ") processado.");
        System.out.println("   Desconto (" + (config.getTaxaDescontoGlobal() * 100) + "%) aplicado. Total líquido: R$" + String.format("%.2f", totalLiquido));

        // 2. Envio (Utiliza o Adapter)
        logistica.enviar(this);

        // 3. Atualiza status
        this.setStatus(StatusPedido.EM_PROCESSAMENTO);
    }
}
