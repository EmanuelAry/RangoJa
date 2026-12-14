package com.mycompany.rangoja.pagamento;

public final class BancoDoValeFactory implements FabricaPagamento {
    @Override
    public ProcessadorPagamento criarProcessador() { return new BancoDoValeProcessador(); }
    @Override
    public GeradorComprovante criarGeradorComprovante() { return new BancoDoValeGeradorComprovante(); }
    @Override
    public ValidadorAntifraude criarValidadorAntifraude() { return new BancoDoValeValidadorAntifraude(); }
}
