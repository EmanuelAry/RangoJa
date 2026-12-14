package com.mycompany.rangoja.pedido;

import com.mycompany.rangoja.dominio.ConfiguracoesPlataforma;
import com.mycompany.rangoja.dominio.ItemCardapio;
import com.mycompany.rangoja.dominio.Restaurante;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

public abstract class Pedido {
    private final String id;
    private final Restaurante restaurante;
    private final FormaRecebimento formaRecebimento;
    private final ConfiguracoesPlataforma configuracoes;
    private final BigDecimal taxaCanal;
    private final Set<FormaRecebimento> formasPermitidas;
    private final List<ItemPedido> itens = new ArrayList<>();

    protected Pedido(String id, Restaurante restaurante, FormaRecebimento formaRecebimento,
                     ConfiguracoesPlataforma configuracoes, BigDecimal taxaCanal,
                     Set<FormaRecebimento> formasPermitidas) {
        this.id = Objects.requireNonNull(id, "id");
        this.restaurante = Objects.requireNonNull(restaurante, "restaurante");
        this.configuracoes = Objects.requireNonNull(configuracoes, "configurações");
        this.taxaCanal = Objects.requireNonNull(taxaCanal, "taxa do canal");
        this.formasPermitidas = EnumSet.copyOf(formasPermitidas);
        this.formaRecebimento = Objects.requireNonNull(formaRecebimento, "forma de recebimento");
        if (!this.formasPermitidas.contains(formaRecebimento)) {
            throw new IllegalArgumentException("Forma de recebimento não permitida para este canal.");
        }
    }

    public void adicionarItem(ItemCardapio item, int quantidade) {
        Objects.requireNonNull(item, "item");
        if (!restaurante.possuiItem(item)) {
            throw new IllegalArgumentException("O item não pertence ao restaurante do pedido.");
        }
        itens.add(new ItemPedido(item, quantidade));
    }

    public BigDecimal calcularSubtotal() {
        return itens.stream().map(ItemPedido::calcularSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public BigDecimal calcularTaxaServico() {
        return calcularSubtotal().multiply(configuracoes.getTaxaServico())
                .setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal calcularTotal() {
        return calcularSubtotal().add(calcularTaxaServico()).add(taxaCanal);
    }

    public List<ItemPedido> getItens() {
        return Collections.unmodifiableList(itens);
    }

    public String getId() { return id; }
    public Restaurante getRestaurante() { return restaurante; }
    public FormaRecebimento getFormaRecebimento() { return formaRecebimento; }
    public BigDecimal getTaxaCanal() { return taxaCanal; }
}
