package com.mycompany.rangoja.pedido;

import com.mycompany.rangoja.dominio.ConfiguracoesPlataforma;
import com.mycompany.rangoja.dominio.Restaurante;

public final class CriadorPedidoTelefone extends CriadorPedido {
    public CriadorPedidoTelefone(GeradorIdPedido geradorId, ConfiguracoesPlataforma configuracoes) {
        super(geradorId, configuracoes);
    }

    @Override
    protected Pedido criarProduto(String id, Restaurante restaurante, FormaRecebimento forma,
                                  ConfiguracoesPlataforma configuracoes) {
        return new PedidoTelefone(id, restaurante, forma, configuracoes);
    }
}
