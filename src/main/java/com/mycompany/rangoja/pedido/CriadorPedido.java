package com.mycompany.rangoja.pedido;

import com.mycompany.rangoja.dominio.ConfiguracoesPlataforma;
import com.mycompany.rangoja.dominio.Restaurante;
import java.util.Objects;

public abstract class CriadorPedido {
    private final GeradorIdPedido geradorId;
    private final ConfiguracoesPlataforma configuracoes;

    protected CriadorPedido(GeradorIdPedido geradorId, ConfiguracoesPlataforma configuracoes) {
        this.geradorId = Objects.requireNonNull(geradorId, "gerador de id");
        this.configuracoes = Objects.requireNonNull(configuracoes, "configurações");
    }

    public final Pedido criarPedido(Restaurante restaurante, FormaRecebimento forma) {
        return criarProduto(geradorId.gerarId(), restaurante, forma, configuracoes);
    }

    protected abstract Pedido criarProduto(String id, Restaurante restaurante,
                                           FormaRecebimento forma,
                                           ConfiguracoesPlataforma configuracoes);
}
