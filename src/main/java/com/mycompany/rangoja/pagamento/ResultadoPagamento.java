package com.mycompany.rangoja.pagamento;

import java.util.Optional;

public final class ResultadoPagamento {
    private final boolean aprovado;
    private final String mensagem;
    private final String comprovante;

    private ResultadoPagamento(boolean aprovado, String mensagem, String comprovante) {
        this.aprovado = aprovado;
        this.mensagem = mensagem;
        this.comprovante = comprovante;
    }

    public static ResultadoPagamento aprovado(String comprovante) {
        return new ResultadoPagamento(true, "Pagamento aprovado.", comprovante);
    }

    public static ResultadoPagamento recusado(String mensagem) {
        return new ResultadoPagamento(false, mensagem, null);
    }

    public boolean isAprovado() { return aprovado; }
    public String getMensagem() { return mensagem; }
    public Optional<String> getComprovante() { return Optional.ofNullable(comprovante); }
}
