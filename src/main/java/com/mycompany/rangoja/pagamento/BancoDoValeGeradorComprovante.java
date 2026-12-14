package com.mycompany.rangoja.pagamento;

import com.mycompany.rangoja.pedido.Pedido;

public final class BancoDoValeGeradorComprovante implements GeradorComprovante {
    @Override
    public String gerar(Pedido pedido) {
        return "Comprovante Banco do Vale - pedido " + pedido.getId() + " - total R$ " + pedido.calcularTotal();
    }
}
