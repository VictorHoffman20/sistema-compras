package com.projetocompras.sistemacompras.config;

public enum ConfiguracaoSistema {

    // A única instância da classe ConfiguracaoSistema
    INSTANCE;

    // Atributos de configuração
    private final String nomeLoja = "Minha Loja de Padrões de Projeto";
    private final double taxaDescontoGlobal = 0.05; // 5% de desconto

    /**
     * Retorna o nome da loja.
     * @return O nome da loja.
     */
    public String getNomeLoja() {
        return nomeLoja;
    }

    /**
     * Retorna a taxa de desconto global.
     * @return A taxa de desconto (ex: 0.05 para 5%).
     */
    public double getTaxaDescontoGlobal() {
        return taxaDescontoGlobal;
    }

    // NOTA: Para acessar esta instância em outras classes, utilize:
    // ConfiguracaoSistema config = ConfiguracaoSistema.INSTANCE;
}