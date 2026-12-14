package com.mycompany.rangoja.pagamento;

public final class PagFacilFactory implements FabricaPagamento {
    @Override
    public ProcessadorPagamento criarProcessador() { return new PagFacilProcessador(); }
    @Override
    public GeradorComprovante criarGeradorComprovante() { return new PagFacilGeradorComprovante(); }
    @Override
    public ValidadorAntifraude criarValidadorAntifraude() { return new PagFacilValidadorAntifraude(); }
}
