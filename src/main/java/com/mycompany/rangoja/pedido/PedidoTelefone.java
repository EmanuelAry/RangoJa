package com.mycompany.rangoja.pedido;

import com.mycompany.rangoja.dominio.ConfiguracoesPlataforma;
import com.mycompany.rangoja.dominio.Restaurante;
import java.math.BigDecimal;
import java.util.EnumSet;

public final class PedidoTelefone extends Pedido {
    private static final BigDecimal TAXA_ATENDIMENTO = new BigDecimal("5.00");

    public PedidoTelefone(String id, Restaurante restaurante, FormaRecebimento forma,
                          ConfiguracoesPlataforma configuracoes) {
        super(id, restaurante, forma, configuracoes, TAXA_ATENDIMENTO,
                EnumSet.of(FormaRecebimento.ENTREGA, FormaRecebimento.RETIRADA));
    }
}
