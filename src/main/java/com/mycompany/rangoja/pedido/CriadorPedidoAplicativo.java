package com.mycompany.rangoja.pedido;

import com.mycompany.rangoja.dominio.ConfiguracoesPlataforma;
import com.mycompany.rangoja.dominio.Restaurante;

public final class CriadorPedidoAplicativo extends CriadorPedido {
    public CriadorPedidoAplicativo(GeradorIdPedido geradorId, ConfiguracoesPlataforma configuracoes) {
        super(geradorId, configuracoes);
    }

    @Override
    protected Pedido criarProduto(String id, Restaurante restaurante, FormaRecebimento forma,
                                  ConfiguracoesPlataforma configuracoes) {
        return new PedidoAplicativo(id, restaurante, forma, configuracoes);
    }
}
