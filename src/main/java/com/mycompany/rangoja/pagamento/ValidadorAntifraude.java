package com.mycompany.rangoja.pagamento;

import com.mycompany.rangoja.pedido.Pedido;

public interface ValidadorAntifraude {
    boolean validar(Pedido pedido);
}
