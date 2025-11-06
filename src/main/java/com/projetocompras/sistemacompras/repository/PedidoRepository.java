package com.projetocompras.sistemacompras.repository;

import com.projetocompras.sistemacompras.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositório que lida com a persistência da entidade Pedido.
 * Ao estender JpaRepository, o Spring Data JPA fornece automaticamente
 * métodos CRUD (save, findById, findAll, etc.).
 */
@Repository // Indica que esta interface é um componente de repositório (opcional, mas boa prática)
public interface PedidoRepository extends JpaRepository<Pedido, Integer> {

    // A assinatura do JpaRepository recebe:
    // 1. O nome da Entidade (Pedido)
    // 2. O tipo da chave primária (Integer, pois o ID do Pedido é Integer)

    // NOTA: Você pode adicionar métodos de busca personalizados aqui,
    // mas os métodos básicos (como save e findById) já estão disponíveis.
}
