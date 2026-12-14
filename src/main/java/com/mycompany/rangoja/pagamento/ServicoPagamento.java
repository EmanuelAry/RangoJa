package com.mycompany.rangoja.pagamento;

import com.mycompany.rangoja.pedido.Pedido;
import java.util.Objects;

public final class ServicoPagamento {
    public ResultadoPagamento pagar(Pedido pedido, FabricaPagamento fabrica) {
        Objects.requireNonNull(pedido, "pedido");
        Objects.requireNonNull(fabrica, "fábrica de pagamento");

        ValidadorAntifraude validador = fabrica.criarValidadorAntifraude();
        if (!validador.validar(pedido)) {
            return ResultadoPagamento.recusado("Pagamento reprovado na validação antifraude.");
        }

        ProcessadorPagamento processador = fabrica.criarProcessador();
        if (!processador.processar(pedido)) {
            return ResultadoPagamento.recusado("Pagamento não aprovado pelo provedor.");
        }

        String comprovante = fabrica.criarGeradorComprovante().gerar(pedido);
        return ResultadoPagamento.aprovado(comprovante);
    }
}
