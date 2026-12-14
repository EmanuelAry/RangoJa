package com.mycompany.rangoja.pedido;

import com.mycompany.rangoja.dominio.ConfiguracoesPlataforma;
import com.mycompany.rangoja.dominio.Restaurante;

public final class CriadorPedidoBalcao extends CriadorPedido {
    public CriadorPedidoBalcao(GeradorIdPedido geradorId, ConfiguracoesPlataforma configuracoes) {
        super(geradorId, configuracoes);
    }

    @Override
    protected Pedido criarProduto(String id, Restaurante restaurante, FormaRecebimento forma,
                                  ConfiguracoesPlataforma configuracoes) {
        return new PedidoBalcao(id, restaurante, forma, configuracoes);
    }
}
