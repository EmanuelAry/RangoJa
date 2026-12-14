package com.mycompany.rangoja.pagamento;

import com.mycompany.rangoja.pedido.Pedido;

public final class PagFacilGeradorComprovante implements GeradorComprovante {
    @Override
    public String gerar(Pedido pedido) {
        return "Comprovante PagFácil - pedido " + pedido.getId() + " - total R$ " + pedido.calcularTotal();
    }
}
