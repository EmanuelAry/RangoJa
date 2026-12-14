package com.mycompany.rangoja.pagamento;

import com.mycompany.rangoja.pedido.Pedido;

public final class BancoDoValeProcessador implements ProcessadorPagamento {
    @Override
    public boolean processar(Pedido pedido) {
        return true;
    }
}
