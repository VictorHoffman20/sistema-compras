package com.projetocompras.sistemacompras.adapter;

public class LogisticaLegadoService implements ILogisticaLegado {
    @Override
    public void enviarPacote(String endereco, String codigoRastreio) {
        // Simulação do processamento de envio do sistema antigo
        System.out.println("\n*** LOGÍSTICA LEGADO (Módulo Antigo) ***");
        System.out.println("  Iniciando despacho do pacote...");
        System.out.println("  -> Endereço LEGADO: " + endereco);
        System.out.println("  -> Rastreio LEGADO: " + codigoRastreio);
        System.out.println("  Despacho concluído com sucesso!");
        System.out.println("******************************************\n");
    }
}
