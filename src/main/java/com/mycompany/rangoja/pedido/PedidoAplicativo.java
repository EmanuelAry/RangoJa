package com.mycompany.rangoja.pedido;

import com.mycompany.rangoja.dominio.ConfiguracoesPlataforma;
import com.mycompany.rangoja.dominio.Restaurante;
import java.math.BigDecimal;
import java.util.EnumSet;

public final class PedidoAplicativo extends Pedido {
    public PedidoAplicativo(String id, Restaurante restaurante, FormaRecebimento forma,
                            ConfiguracoesPlataforma configuracoes) {
        super(id, restaurante, forma, configuracoes, BigDecimal.ZERO,
                EnumSet.of(FormaRecebimento.ENTREGA, FormaRecebimento.RETIRADA));
    }
}
