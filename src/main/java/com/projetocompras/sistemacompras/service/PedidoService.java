package com.projetocompras.sistemacompras.service;

import com.projetocompras.sistemacompras.adapter.LogisticaAdapter;
import com.projetocompras.sistemacompras.config.ConfiguracaoSistema;
import com.projetocompras.sistemacompras.controller.PedidoRequest;
import com.projetocompras.sistemacompras.factory.IPedido;
import com.projetocompras.sistemacompras.factory.PedidoFactory;
import com.projetocompras.sistemacompras.model.Pedido;
import com.projetocompras.sistemacompras.model.StatusPedido;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

@Service
public class PedidoService {

    // Dependências injetadas pelo Spring
    private final PedidoFactory pedidoFactory;
    private final LogisticaAdapter logisticaAdapter;

    // Acesso ao Singleton (ConfiguracaoSistema.INSTANCE)
    private final ConfiguracaoSistema configuracao = ConfiguracaoSistema.INSTANCE;

    // Simulação de Repositório/Banco de Dados (para o GET /pedidos/{id})
    private final Map<Integer, Pedido> pedidosEmMemoria = new HashMap<>();
    private final Random random = new Random();

    /**
     * Injeção das dependências (Factory e Adapter) via construtor.
     */
    public PedidoService(PedidoFactory pedidoFactory, LogisticaAdapter logisticaAdapter) {
        this.pedidoFactory = pedidoFactory;
        this.logisticaAdapter = logisticaAdapter;
    }

    /**
     * Orquestra a criação e o processamento de um novo pedido, utilizando todos os Padrões.
     */
    public Pedido criarEProcessar(PedidoRequest request) {

        // 1. Utiliza a Factory para obter a implementação correta (Comum ou Expresso)
        IPedido pedidoCriado = pedidoFactory.criarPedido(request.getTipo());

        // Downcast para Pedido base para acessar setters
        Pedido pedidoBase = (Pedido) pedidoCriado;

        // 2. Preenche os dados do Pedido e gera IDs/Rastreio
        pedidoBase.setItens(request.getItens());
        pedidoBase.setEnderecoEntrega(request.getEnderecoEntrega());

        Integer novoId = random.nextInt(9000) + 1000;
        pedidoBase.setId(novoId);
        pedidoBase.setCodigoRastreio("RA" + novoId + random.nextInt(99));

        System.out.println("\n--- PROCESSAMENTO INICIADO ---");
        System.out.println("Loja (Singleton): " + configuracao.getNomeLoja());

        // 3. Processa o pedido (chama o método polimórfico de PedidoComum ou PedidoExpresso)
        // A lógica interna deste método usará o LogisticaAdapter e o ConfiguracaoSistema.
        pedidoCriado.processarPedido(logisticaAdapter, configuracao);

        System.out.println("Status final: " + pedidoBase.getStatus());
        System.out.println("--- PROCESSAMENTO CONCLUÍDO ---\n");

        // 4. Salva o pedido na simulação do "repositório"
        pedidosEmMemoria.put(novoId, pedidoBase);

        return pedidoBase;
    }

    /**
     * Simula a busca de um pedido no repositório (para o GET /pedidos/{id}).
     */
    public Pedido buscarPorId(Integer id) {
        // Em um projeto real, seria: pedidoRepository.findById(id).orElse(null);
        return pedidosEmMemoria.get(id);
    }
}
