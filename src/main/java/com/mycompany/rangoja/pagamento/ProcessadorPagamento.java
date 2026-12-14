package com.mycompany.rangoja.pagamento;

import com.mycompany.rangoja.pedido.Pedido;

public interface ProcessadorPagamento {
    boolean processar(Pedido pedido);
}
