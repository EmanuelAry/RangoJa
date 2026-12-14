package com.mycompany.rangoja.pagamento;

import com.mycompany.rangoja.pedido.Pedido;

public final class BancoDoValeValidadorAntifraude implements ValidadorAntifraude {
    @Override
    public boolean validar(Pedido pedido) {
        return true;
    }
}
