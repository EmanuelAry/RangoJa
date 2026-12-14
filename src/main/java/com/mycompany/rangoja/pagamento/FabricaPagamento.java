package com.mycompany.rangoja.pagamento;

public interface FabricaPagamento {
    ProcessadorPagamento criarProcessador();
    GeradorComprovante criarGeradorComprovante();
    ValidadorAntifraude criarValidadorAntifraude();
}
