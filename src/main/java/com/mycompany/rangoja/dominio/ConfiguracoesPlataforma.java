package com.mycompany.rangoja.dominio;

import java.math.BigDecimal;
import java.util.Objects;

public final class ConfiguracoesPlataforma {
    private final BigDecimal taxaServico;
    private final BigDecimal raioMaximoEntregaKm;

    public ConfiguracoesPlataforma(BigDecimal taxaServico, BigDecimal raioMaximoEntregaKm) {
        this.taxaServico = Objects.requireNonNull(taxaServico, "taxa de serviço");
        this.raioMaximoEntregaKm = Objects.requireNonNull(raioMaximoEntregaKm, "raio máximo de entrega");
        if (taxaServico.signum() < 0 || raioMaximoEntregaKm.signum() < 0) {
            throw new IllegalArgumentException("As configurações não podem ser negativas.");
        }
    }

    public BigDecimal getTaxaServico() { return taxaServico; }
    public BigDecimal getRaioMaximoEntregaKm() { return raioMaximoEntregaKm; }
}
