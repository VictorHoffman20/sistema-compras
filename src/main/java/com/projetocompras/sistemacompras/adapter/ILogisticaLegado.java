package com.projetocompras.sistemacompras.adapter;

public interface ILogisticaLegado {

    /**
     * Envia um pacote usando a interface legada.
     * @param endereco O endereço de destino do pacote.
     * @param codigoRastreio O código de rastreio interno do sistema legado.
     */
    void enviarPacote(String endereco, String codigoRastreio);
}
