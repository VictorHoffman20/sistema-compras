package com.projetocompras.sistemacompras.adapter;

import com.projetocompras.sistemacompras.model.Pedido;
import org.springframework.stereotype.Component;

@Component // Anotação Spring para que o PedidoService possa injetar este Adapter
public class LogisticaAdapter implements ILogistica {

    // O Adapter armazena e usa a instância da interface LEGADA
    private final ILogisticaLegado logisticaLegado;

    public LogisticaAdapter() {
        // Inicializa a implementação concreta do serviço legado
        this.logisticaLegado = new LogisticaLegadoService();
    }

    @Override
    public void enviar(Pedido pedido) {
        // Passo de ADAPTAÇÃO:
        // 1. Pega os dados do objeto Pedido (o que o sistema novo fornece).
        String endereco = pedido.getEnderecoEntrega();
        String codigoRastreio = pedido.getCodigoRastreio();

        // 2. Chama o método do serviço legado, usando os dados adaptados
        // (o que o sistema antigo espera).
        logisticaLegado.enviarPacote(endereco, codigoRastreio);
    }
}
